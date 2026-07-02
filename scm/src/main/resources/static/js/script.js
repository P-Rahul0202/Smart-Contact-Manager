console.log("Script loaded");


let currentTheme = getTheme();

document.addEventListener('DOMContentLoaded', () => {
   changeTheme();
})


function changeTheme() {
    document.querySelector("html").classList.add(currentTheme);

    const changeThemeButton = document.querySelector('#theme_change_button');
    changeThemeButton.addEventListener("click", (event) => {
        console.log("Change Theme button is clicked");

        let oldTheme = currentTheme;

        if(currentTheme == "dark"){
            currentTheme="light";
        }else{
            currentTheme="dark";
        }

        setTheme(currentTheme);

        document.querySelector("html").classList.remove(oldTheme);

        document.querySelector("html").classList.add(currentTheme);

        changeThemeButton.querySelector('span').textContent=currentTheme == 'light'?'Dark':'Light';

    });
}


function setTheme(theme){
    localStorage.setItem("theme",theme);
}

function getTheme(){
    let theme = localStorage.getItem("theme");
    return theme ? theme : "Light";
}
