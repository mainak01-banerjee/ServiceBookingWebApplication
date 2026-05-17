package in.astrosatyaski.Web.services;

import com.fasterxml.jackson.databind.ObjectMapper;
import in.astrosatyaski.Web.Responses.OpenAIResponse;
import in.astrosatyaski.Web.module.Flag;
import in.astrosatyaski.Web.module.Horoscope;
import in.astrosatyaski.Web.module.Sign;
import in.astrosatyaski.Web.requests.ReadingPOJO;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.scheduling.annotation.Async;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.net.URI;
import java.net.URISyntaxException;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.chrono.ChronoLocalDate;
import java.time.temporal.TemporalAdjusters;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CompletableFuture;

@Slf4j
@Service
@RequiredArgsConstructor
public class GenerateReadingsService {

    private final HoroscopeService horoscopeService;

    private final MessageService messageService;

    @Value("${open.ai.api.secret.key}")
    private String openAISecretKey;

    @Value("${open.ai.organization.id}")
    private String organizationId;

    @Value("${open.ai.project.id}")
    private String projectId;

    //,"taurus","gemini","cancer","leo","virgo","libra","scorpio","sagittarius","capricorn","aquarius","pisces"

    private static final String[] signs={"aries","taurus","gemini","cancer","leo","virgo","libra","scorpio","sagittarius","capricorn","aquarius","pisces"};





    public void populateRedingOnappStart() {
        LocalDate today = LocalDate.now();
        LocalTime now = LocalTime.now();
        LocalDate weekStart=today.with(TemporalAdjusters.previousOrSame(DayOfWeek.MONDAY));
        LocalDate weekEnd =today.with(TemporalAdjusters.nextOrSame(DayOfWeek.SUNDAY));

        log.info("Starting Astrosatyaki.in app on date: {} Time: {}", today, now);
        //if time is after 00:30 we are way past the auto generation time of the app and so wee need to generate readings
        if(now.isAfter(LocalTime.of(0,5))){
            log.info("Time now: {} we are Past Reading Generation Time {}",now,LocalTime.of(0,30));
            log.info("Generating Readings:");
            //not last day of the year not nessesary to generate yearly reading for one day when starting the app
            if(!today.equals(today.withMonth(12).withDayOfMonth(31))){

                if(horoscopeService.getAllHoroscopeByYear(today.getYear()).isEmpty()){

                    log.info("No Yearly Horoscope found for this year.Generating Yearly Horoscope...");
                    // put yearly prediction with date:1-1-year removal date: 31-12-year
                    LocalDate generationDate = today.withMonth(1).withDayOfMonth(1);
                    LocalDate removalDate = today.withMonth(12).withDayOfMonth(1);
                    log.info("Generating Yearly Reading: {}----{}", generationDate, removalDate);
                    //get yearly prompt
                    List<CompletableFuture<Void>> futures = new ArrayList<>();
                    for(String sign: signs) {
                        String prompt = "Generate a JSON astrology Yearly prediction for the zodiac sign " + sign + " for the date " +
                                generationDate +" to "+ removalDate +
                                ". The JSON should include four fields: general, career, love, and finance. " +
                                "Each field should be 100 words or more (total ~400+ words per sign). " +
                                "Return the output in this format:\\n" +
                                "{\\n" +
                                "  \\\"general\\\": \\\"...\\\",\\n" +
                                "  \\\"career\\\": \\\"...\\\",\\n" +
                                "  \\\"love\\\": \\\"...\\\",\\n" +
                                "  \\\"finance\\\": \\\"...\\\"\\n" +
                                "}";
                        CompletableFuture<String> future = getAIResponse(prompt);
                        futures.add(future.thenAccept(json -> {
                            if (json != null) handleYearlyReading(json, sign,generationDate,removalDate);
                        }));
                    }
                }

            }


            // not last day of month generating monthly reading on last day of month is not nessesary while starting the app
            if (!today.equals(today.withDayOfMonth(today.lengthOfMonth()))){
               // monthly horoscope fill  generation date 1-month-year removal date : 29/30/31-month-year
               if(horoscopeService.getAllHoroscopeByMonth(today.getMonth().getValue()).isEmpty()){
                   log.info("No Monthly horoscopes found for this Month.Generating Monthly Horoscopes...");
                   LocalDate generationDate = today.withDayOfMonth(1);
                   LocalDate removalDate = today.withDayOfMonth(today.lengthOfMonth());
                   List<CompletableFuture<Void>> futures = new ArrayList<>();
                   for(String sign: signs) {
                       String prompt = "Generate a JSON astrology Monthly prediction for the zodiac sign " + sign + " for the date " +
                               generationDate +" to "+removalDate+
                               ". The JSON should include four fields: general, career, love, and finance. " +
                               "Each field should be 100 words or more (total ~400+ words per sign). " +
                               "Return the output in this format:\\n" +
                               "{\\n" +
                               "  \\\"general\\\": \\\"...\\\",\\n" +
                               "  \\\"career\\\": \\\"...\\\",\\n" +
                               "  \\\"love\\\": \\\"...\\\",\\n" +
                               "  \\\"finance\\\": \\\"...\\\"\\n" +
                               "}";
                       CompletableFuture<String> future = getAIResponse(prompt);
                       futures.add(future.thenAccept(json -> {
                           if (json != null) handleMonthlyReading(json, sign,generationDate,removalDate);
                       }));
                   }


               }
           }





            //generating weekly reading on last day of week is not nessesary while starting the app
            if(!today.equals(weekEnd)){
                if(horoscopeService.getAllHoroscopeByDateAndFlag(weekStart,Flag.weekly).isEmpty()){
                    log.info("No weekly horoscopes found for this week.Generating Weekly horoscope....");
                    LocalDate removalDate = today.with(TemporalAdjusters.nextOrSame(DayOfWeek.SUNDAY));
                    List<CompletableFuture<Void>> futures = new ArrayList<>();
                    for (String sign:signs){
                        String prompt = "Generate a JSON astrology weekly prediction for the zodiac sign " + sign + " for the date " +
                                weekStart +" to "+removalDate+
                                ". The JSON should include four fields: general, career, love, and finance. " +
                                "Each field should be 100 words or more (total ~400+ words per sign). " +
                                "Return the output in this format:\\n" +
                                "{\\n" +
                                "  \\\"general\\\": \\\"...\\\",\\n" +
                                "  \\\"career\\\": \\\"...\\\",\\n" +
                                "  \\\"love\\\": \\\"...\\\",\\n" +
                                "  \\\"finance\\\": \\\"...\\\"\\n" +
                                "}";
                        CompletableFuture<String> future = getAIResponse(prompt);
                        futures.add(future.thenAccept(json -> {
                            if (json != null) handleWeeklyReading(json, sign,weekStart,removalDate);
                        }));
                    }


                }
            }

            // generating daily reading while staring the app is not nessesary just wait for next day reading while starting the app

        }
        else{
            if(!today.equals(LocalDate.of(today.getYear(), 1,1))){
                if(horoscopeService.getAllHoroscopeByYear(today.getYear()).isEmpty()){

                    // put yearly prediction with date:1-1-year removal date: 31-12-year
                    LocalDate generationDate = today.withMonth(1).withDayOfMonth(1);
                    LocalDate removalDate = today.withMonth(12).withDayOfMonth(1);
                    log.info("Generating Yearly Reading: {}----{}", generationDate, removalDate);
                    //get yearly prompt
                    List<CompletableFuture<Void>> futures = new ArrayList<>();
                    for(String sign: signs) {
                        String prompt = "Generate a JSON astrology Yearly prediction for the zodiac sign " + sign + " for the date " +
                                generationDate +" to "+ removalDate +
                                ". The JSON should include four fields: general, career, love, and finance. " +
                                "Each field should be 100 words or more (total ~400+ words per sign). " +
                                "Return the output in this format:\\n" +
                                "{\\n" +
                                "  \\\"general\\\": \\\"...\\\",\\n" +
                                "  \\\"career\\\": \\\"...\\\",\\n" +
                                "  \\\"love\\\": \\\"...\\\",\\n" +
                                "  \\\"finance\\\": \\\"...\\\"\\n" +
                                "}";
                        CompletableFuture<String> future = getAIResponse(prompt);
                        futures.add(future.thenAccept(json -> {
                            if (json != null) handleYearlyReading(json, sign,generationDate,removalDate);
                        }));
                    }

                }
            }
            if(!today.equals(today.withDayOfMonth(1))){
                if(horoscopeService.getAllHoroscopeByMonth(today.getMonth().getValue()).isEmpty()){
                    LocalDate generationDate = today.withDayOfMonth(1);
                    LocalDate removalDate = today.withDayOfMonth(today.lengthOfMonth());
                    List<CompletableFuture<Void>> futures = new ArrayList<>();
                    for(String sign: signs) {
                        String prompt = "Generate a JSON astrology Monthly prediction for the zodiac sign " + sign + " for the date " +
                                generationDate +" to "+removalDate+
                                ". The JSON should include four fields: general, career, love, and finance. " +
                                "Each field should be 100 words or more (total ~400+ words per sign). " +
                                "Return the output in this format:\\n" +
                                "{\\n" +
                                "  \\\"general\\\": \\\"...\\\",\\n" +
                                "  \\\"career\\\": \\\"...\\\",\\n" +
                                "  \\\"love\\\": \\\"...\\\",\\n" +
                                "  \\\"finance\\\": \\\"...\\\"\\n" +
                                "}";
                        CompletableFuture<String> future = getAIResponse(prompt);
                        futures.add(future.thenAccept(json -> {
                            if (json != null) handleMonthlyReading(json, sign,generationDate,removalDate);
                        }));
                    }


                }
            }

            if(!today.equals(weekStart)){
                if(horoscopeService.getAllHoroscopeByDateAndFlag(weekStart,Flag.weekly).isEmpty()){
                    LocalDate removalDate = today.with(TemporalAdjusters.nextOrSame(DayOfWeek.SUNDAY));
                    List<CompletableFuture<Void>> futures = new ArrayList<>();
                    for (String sign:signs){
                        String prompt = "Generate a JSON astrology weekly prediction for the zodiac sign " + sign + " for the date " +
                                weekStart +" to "+removalDate+
                                ". The JSON should include four fields: general, career, love, and finance. " +
                                "Each field should be 100 words or more (total ~400+ words per sign). " +
                                "Return the output in this format:\\n" +
                                "{\\n" +
                                "  \\\"general\\\": \\\"...\\\",\\n" +
                                "  \\\"career\\\": \\\"...\\\",\\n" +
                                "  \\\"love\\\": \\\"...\\\",\\n" +
                                "  \\\"finance\\\": \\\"...\\\"\\n" +
                                "}";
                        CompletableFuture<String> future = getAIResponse(prompt);
                        futures.add(future.thenAccept(json -> {
                            if (json != null) handleWeeklyReading(json, sign,weekStart,removalDate);
                        }));
                    }


                }
            }
        }

    }


    @Scheduled(cron = "0 5 0 * * *")
    public void generateDailyReadings() {

        if(!horoscopeService.getAllHoroscopeByDateAndFlag(LocalDate.now(),Flag.daily).isEmpty()) {
            return ;
        }

        List<CompletableFuture<Void>> futures = new ArrayList<>();
        for (String sign:signs){
            String prompt = "Generate a JSON astrology prediction for the zodiac sign " + sign + " for the date " +
                    LocalDate.now() +
                    ". The JSON should include four fields: general, career, love, and finance. " +
                    "Each field should be 100 words or more (total ~400+ words per sign). " +
                    "Return the output in this format:\\n" +
                    "{\\n" +
                    "  \\\"general\\\": \\\"...\\\",\\n" +
                    "  \\\"career\\\": \\\"...\\\",\\n" +
                    "  \\\"love\\\": \\\"...\\\",\\n" +
                    "  \\\"finance\\\": \\\"...\\\"\\n" +
                    "}";
            CompletableFuture<String> future = getAIResponse(prompt);
            futures.add(future.thenAccept(json -> {
                if (json != null) handleDailyReading(json, sign);
            }));
        }



    }

    @Scheduled(cron = "0 5 0 * * Mon")
    public void generateWeeklyReadings(){
        LocalDate generationDate=LocalDate.now();
        LocalDate removalDate = generationDate.plusDays(6);

        if(!horoscopeService.getAllHoroscopeByDateAndFlag(LocalDate.now(),Flag.weekly).isEmpty()) {
            return ;
        }
        List<CompletableFuture<Void>> futures = new ArrayList<>();
        for (String sign:signs){
            String prompt = "Generate a JSON astrology weekly prediction for the zodiac sign " + sign + " for the date " +
                    LocalDate.now() +" to "+LocalDate.now().plusDays(6)+
                    ". The JSON should include four fields: general, career, love, and finance. " +
                    "Each field should be 100 words or more (total ~400+ words per sign). " +
                    "Return the output in this format:\\n" +
                    "{\\n" +
                    "  \\\"general\\\": \\\"...\\\",\\n" +
                    "  \\\"career\\\": \\\"...\\\",\\n" +
                    "  \\\"love\\\": \\\"...\\\",\\n" +
                    "  \\\"finance\\\": \\\"...\\\"\\n" +
                    "}";
            CompletableFuture<String> future = getAIResponse(prompt);
            futures.add(future.thenAccept(json -> {
                if (json != null) handleWeeklyReading(json, sign,generationDate,removalDate);
            }));
        }



    }



    @Scheduled(cron="0 5 0 1 * *")
    public void generateMonthlyReadings(){


        if(!horoscopeService.getAllHoroscopeByDateAndFlag(LocalDate.now(),Flag.monthly).isEmpty()) {
            return ;
        }
        List<CompletableFuture<Void>> futures = new ArrayList<>();
        for (String sign:signs){
            LocalDate generationDate = LocalDate.now();
            LocalDate removalDate =LocalDate.now().plusMonths(1).minusDays(1);
            String prompt = "Generate a JSON astrology Monthly prediction for the zodiac sign " + sign + " for the date " +
                    generationDate+" to "+removalDate+
                    ". The JSON should include four fields: general, career, love, and finance. " +
                    "Each field should be 100 words or more (total ~400+ words per sign). " +
                    "Return the output in this format:\\n" +
                    "{\\n" +
                    "  \\\"general\\\": \\\"...\\\",\\n" +
                    "  \\\"career\\\": \\\"...\\\",\\n" +
                    "  \\\"love\\\": \\\"...\\\",\\n" +
                    "  \\\"finance\\\": \\\"...\\\"\\n" +
                    "}";
            CompletableFuture<String> future = getAIResponse(prompt);
            futures.add(future.thenAccept(json -> {
                if (json != null) handleMonthlyReading(json, sign,generationDate,removalDate);
            }));

        }


    }

    @Scheduled(cron="0 5 00 1 1 *")
    public void generateYearlyReadings(){

        LocalDate def=LocalDate.now().withMonth(1).withDayOfMonth(1);
        LocalDate remdef=LocalDate.now().withMonth(12).withDayOfMonth(1);

        if(!horoscopeService.getAllHoroscopeByDateAndFlag(LocalDate.now(),Flag.yearly).isEmpty()) {
            return ;
        }
        List<CompletableFuture<Void>> futures = new ArrayList<>();
        for (String sign:signs){
            String prompt = "Generate a JSON astrology Yearly prediction for the zodiac sign " + sign + " for the date " +
                    def +" to "+remdef +
                    ". The JSON should include four fields: general, career, love, and finance. " +
                    "Each field should be 100 words or more (total ~400+ words per sign). " +
                    "Return the output in this format:\\n" +
                    "{\\n" +
                    "  \\\"general\\\": \\\"...\\\",\\n" +
                    "  \\\"career\\\": \\\"...\\\",\\n" +
                    "  \\\"love\\\": \\\"...\\\",\\n" +
                    "  \\\"finance\\\": \\\"...\\\"\\n" +
                    "}";
            CompletableFuture<String> future = getAIResponse(prompt);
            futures.add(future.thenAccept(json -> {
                if (json != null) handleYearlyReading(json, sign,def, remdef);
            }));
        }


    }

    private void handleYearlyReading(String jsonReading,String sign,LocalDate date,LocalDate removalDate)  {
        if (!jsonReading.trim().startsWith("{") || !jsonReading.trim().endsWith("}")) {
            log.warn("OpenAI response is not valid JSON: {}", jsonReading);

            return;
        }
        ObjectMapper objectMapper = new ObjectMapper();
        try {
            ReadingPOJO reading = objectMapper.readValue(jsonReading, ReadingPOJO.class);
//            log.info("Reading parsed successfully: {}", reading);
//
//            log.info("General: {}", reading.getGeneral());
//            log.info("Career: {}", reading.getCareer());
//            log.info("Love: {}", reading.getLove());
//            log.info("Finance: {}", reading.getFinance());

            Horoscope horoscope = Horoscope
                    .builder()
                    .general(reading.getGeneral())
                    .career(reading.getCareer())
                    .love(reading.getLove())
                    .finance(reading.getFinance())
                    .date(date)
                    .removalDate(removalDate)
                    .flag(Flag.yearly)
                    .month(LocalDate.now().getMonthValue())
                    .year(LocalDate.now().getYear())
                    .sign(Sign.valueOf(sign))
                    .build();

            horoscopeService.saveHoroscope(horoscope);
            log.info("horoscope saved with generation date: "+horoscope.getDate()+" removal date: "+horoscope.getRemovalDate());

        } catch (Exception e) {
            log.error("Failed to parse reading JSON: {}", jsonReading, e);
        }
    }

    private void handleMonthlyReading(String jsonReading,String sign,LocalDate generationDate,LocalDate removalDate){
        if (!jsonReading.trim().startsWith("{") || !jsonReading.trim().endsWith("}")) {
            log.warn("OpenAI response is not valid JSON: {}", jsonReading);
            return;
        }
        ObjectMapper objectMapper = new ObjectMapper();
        try {
            ReadingPOJO reading = objectMapper.readValue(jsonReading, ReadingPOJO.class);
//            log.info("Reading parsed successfully: {}", reading);
//
//            log.info("General: {}", reading.getGeneral());
//            log.info("Career: {}", reading.getCareer());
//            log.info("Love: {}", reading.getLove());
//            log.info("Finance: {}", reading.getFinance());

            Horoscope horoscope = Horoscope
                    .builder()
                    .general(reading.getGeneral())
                    .career(reading.getCareer())
                    .love(reading.getLove())
                    .finance(reading.getFinance())
                    .date(generationDate)
                    .removalDate(removalDate)
                    .flag(Flag.monthly)
                    .month(LocalDate.now().getMonthValue())
                    .year(LocalDate.now().getYear())
                    .sign(Sign.valueOf(sign))
                    .build();

            horoscopeService.saveHoroscope(horoscope);
            log.info("horoscope saved with generation date: "+horoscope.getDate()+" removal date: "+horoscope.getRemovalDate());

        } catch (Exception e) {
            log.error("Failed to parse reading JSON: {}", jsonReading, e);
        }
    }

    private void handleWeeklyReading(String jsonReading,String sign,LocalDate generationDate,LocalDate removalDate){
        if (!jsonReading.trim().startsWith("{") || !jsonReading.trim().endsWith("}")) {
            log.warn("OpenAI response is not valid JSON: {}", jsonReading);
            return;
        }
        ObjectMapper objectMapper = new ObjectMapper();
        try {
            ReadingPOJO reading = objectMapper.readValue(jsonReading, ReadingPOJO.class);
//            log.info("Reading parsed successfully: {}", reading);
//
//            log.info("General: {}", reading.getGeneral());
//            log.info("Career: {}", reading.getCareer());
//            log.info("Love: {}", reading.getLove());
//            log.info("Finance: {}", reading.getFinance());

            Horoscope horoscope = Horoscope
                    .builder()
                    .general(reading.getGeneral())
                    .career(reading.getCareer())
                    .love(reading.getLove())
                    .finance(reading.getFinance())
                    .date(generationDate)
                    .removalDate(removalDate)
                    .flag(Flag.weekly)
                    .month(LocalDate.now().getMonthValue())
                    .year(LocalDate.now().getYear())
                    .sign(Sign.valueOf(sign))
                    .build();

            horoscopeService.saveHoroscope(horoscope);
            log.info("horoscope saved with generation date: "+horoscope.getDate()+" removal date: "+horoscope.getRemovalDate());

        } catch (Exception e) {
            log.error("Failed to parse reading JSON: {}", jsonReading, e);
        }
    }

    private void handleDailyReading(String jsonReading, String sign){
        if (!jsonReading.trim().startsWith("{") || !jsonReading.trim().endsWith("}")) {
            log.warn("OpenAI response is not valid JSON: {}", jsonReading);
            return;
        }
        ObjectMapper objectMapper = new ObjectMapper();
        try {
            ReadingPOJO reading = objectMapper.readValue(jsonReading, ReadingPOJO.class);
//            log.info("Reading parsed successfully: {}", reading);
//
//            log.info("General: {}", reading.getGeneral());
//            log.info("Career: {}", reading.getCareer());
//            log.info("Love: {}", reading.getLove());
//            log.info("Finance: {}", reading.getFinance());

            Horoscope horoscope = Horoscope
                    .builder()
                    .general(reading.getGeneral())
                    .career(reading.getCareer())
                    .love(reading.getLove())
                    .finance(reading.getFinance())
                    .date(LocalDate.now())
                    .removalDate(LocalDate.now())
                    .flag(Flag.daily)
                    .month(LocalDate.now().getMonthValue())
                    .year(LocalDate.now().getYear())
                    .sign(Sign.valueOf(sign))
                    .build();

                horoscopeService.saveHoroscope(horoscope);
                log.info("horoscope saved with generation date: "+horoscope.getDate()+" removal date: "+horoscope.getRemovalDate());

        } catch (Exception e) {
            log.error("Failed to parse reading JSON: {}", jsonReading, e);
        }


    }

    @Async
    protected CompletableFuture<String> getAIResponse(String prompt) {
        try {
            HttpClient client = HttpClient.newHttpClient();


//            log.info("escaped prompt: "+ prompt);

            String requestBody = "{\n" +
                    "  \"model\": \"gpt-4.1-nano\",\n" +
                    "  \"messages\": [\n" +
                    "    {\"role\": \"system\", \"content\": \"You are an expert astrologer who gives daily predictions in JSON only.Return Strictly a valid JSON object\"},\n" +
                    "    {\"role\": \"user\", \"content\": \"" + prompt + "\"}\n" +
                    "  ]\n" +
                    "}";

            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create("https://api.openai.com/v1/chat/completions"))
                    .header("Content-Type", "application/json")
                    .header("Authorization", "Bearer " + openAISecretKey)
                    .header("OpenAI-Organization", organizationId)
                    .header("OpenAI-Project", projectId)
                    .POST(HttpRequest.BodyPublishers.ofString(requestBody))
                    .build();

            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

            ObjectMapper mapper = new ObjectMapper();

            OpenAIResponse openAIResponse = mapper.readValue(response.body(), OpenAIResponse.class);

            return CompletableFuture.completedFuture(openAIResponse.getChoices().getFirst().getMessage().getContent());

        } catch (Exception e) {
            log.error("API request failed: {}", e.getMessage(), e);
            return CompletableFuture.completedFuture(null);
        }
    }



}
