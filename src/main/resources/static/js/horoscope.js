function toggleReadings(letter){
    const weeklyReadings =document.getElementById("weekly-reading");
    const dailyReadings =document.getElementById("daily-reading");
    const monthlyReadings =document.getElementById("monthly-reading");
    const yearlyReadings =document.getElementById("yearly-reading");

    const wbutton=document.getElementById("w");
    const dbutton=document.getElementById("d");
    const mbutton=document.getElementById("m");
    const ybutton=document.getElementById("y");


    weeklyReadings.style.display="none";
    dailyReadings.style.display="none";
    monthlyReadings.style.display="none";
    yearlyReadings.style.display="none";

    if(letter === 'd'){
        dailyReadings.style.display="flex";
        dbutton.style.backgroundColor="white";
        dbutton.style.color="black";
        weeklyReadings.style.display="none";
        wbutton.style.backgroundColor="transparent";
        wbutton.style.color="white";
        monthlyReadings.style.display="none";
        mbutton.style.backgroundColor="transparent";
        mbutton.style.color="white";
        yearlyReadings.style.display="none";
        ybutton.style.backgroundColor="transparent";
        ybutton.style.color="white";
    }
    else if(letter === 'w'){
        weeklyReadings.style.display="flex";
        wbutton.style.backgroundColor="white";
        wbutton.style.color="black";
        dailyReadings.style.display="none";
        dbutton.style.backgroundColor="transparent";
        dbutton.style.color="white";
        monthlyReadings.style.display="none";
        mbutton.style.backgroundColor="transparent";
        mbutton.style.color="white";
        yearlyReadings.style.display="none";
        ybutton.style.backgroundColor="transparent";
        ybutton.style.color="white";
    }
    else if(letter==='m'){
        monthlyReadings.style.display="flex";
        mbutton.style.backgroundColor="white";
        mbutton.style.color="black";
        dailyReadings.style.display="none";
        dbutton.style.backgroundColor="transparent";
        dbutton.style.color="white";
        weeklyReadings.style.display="none";
        wbutton.style.backgroundColor="transparent";
        wbutton.style.color="white";
        yearlyReadings.style.display="none";
        ybutton.style.backgroundColor="transparent";
        ybutton.style.color="white";
    }
    else if(letter==='y'){
        yearlyReadings.style.display="flex";
        ybutton.style.backgroundColor="white";
        ybutton.style.color="black";
        dailyReadings.style.display="none";
        dbutton.style.backgroundColor="transparent";
        dbutton.style.color="white";
        weeklyReadings.style.display="none";
        wbutton.style.backgroundColor="transparent";
        wbutton.style.color="white";
        monthlyReadings.style.display="none";
        mbutton.style.backgroundColor="transparent";
        mbutton.style.color="white";
    }


}