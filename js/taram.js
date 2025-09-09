const popImgs = document.querySelectorAll(".img");
var overlay = document.querySelector(".popup");
var cancel = document.querySelector(".cancel");
const ani = document.getElementById("resMsg");
var cancell = document.getElementById("cancel");

popImgs.forEach(function(img){
    img.addEventListener("click",function(){
        popup(this.src,this.dataset.caption);
    });
});

function popup(src,caption){
    overlay.style.display = "flex";
    document.body.style.overflowY = "hidden";
    overlay.querySelector("img").src = src;
    overlay.querySelector(".caption").textContent = caption;
}

function imageCancel(){
    overlay.style.display = "none";
    document.body.style.overflowY = "scroll";
}

function send(){
fetch("http://localhost:8081/taram/contactUs",{
    method:"post",
    headers:{"Content-Type":"application/json"},
    body:JSON.stringify({
        name: document.getElementById("name").value,
        email:document.getElementById("email").value,
        phone:document.getElementById("phone").value,
        msg:document.getElementById("msg").value
    })
}).then(response => response.json()).then(res => {
    if((res.sts && res.sts !==null) && res.sts.trim() !== ""){
    ani.style.display = "inline-flex";
    ani.style.color = "lightgreen";
    ani.textContent = res.sts;
    ani.addEventListener("animationend",function(){
        ani.style.display = "none";
    })
    document.getElementById("name").value = "";
    document.getElementById("email").value = "";
    document.getElementById("phone").value = "";
    document.getElementById("msg").value = "";
}
    else{
        ani.style.display = "inline-flex";
        ani.style.color="orange";
        ani.textContent = "Please fill all the fields!";
        ani.addEventListener("animationend",function(){
            ani.style.display = "none";
        })
    }
}).catch(error => {
    ani.style.display = "inline-flex";
    ani.textContent = "Error occured!";
    ani.style.color = "red";
    ani.addEventListener("animationend",function(){
        ani.style.display = "none";
    })
})
}

function clearing(){
    document.getElementById("name").value = "";
    document.getElementById("email").value = "";
    document.getElementById("phone").value = "";
    document.getElementById("msg").value = "";
}