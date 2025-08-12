
// document.getElementById("addBtn").addEventListener("click", function () {
//   const taskInput = document.getElementById("taskInput");
//   const taskText = taskInput.value.trim();

//   if (taskText !== "") {
//     const li = document.createElement("li");
//     li.className = "list-group-item";

//     li.innerHTML = `<span>${taskText}</span>

//       <input type="checkbox" id="agree">
//       <button class="delete-btn"><i class="fas fa-trash-alt"></i></button>
      
//       `;

//     li.querySelector(".delete-btn").addEventListener("click", function () {
//       li.remove();
//     });

//     document.getElementById("taskList").appendChild(li);
//     taskInput.value = "";
//   }
// });


document.getElementById("addBtn").addEventListener("click", function () {
  const taskInput = document.getElementById("taskInput");
  const taskText = taskInput.value.trim();

  if (taskText !== "") {
    const li = document.createElement("li");
    li.className = "list-group-item";

    li.innerHTML = `
      <span>${taskText}</span>
      <input type="checkbox" class="task-check">
      <button class="delete-btn"><i class="fas fa-trash-alt"></i></button>
      <button class="update">update</button>
    `;

  
    li.querySelector(".task-check").addEventListener("change", function () {
      if (this.checked) {
        showMessage("✅ Your task is completed!");
      }
      else{
        showMessage("Task is not end");
      }
    });

    
    li.querySelector(".delete-btn").addEventListener("click", function () {
      li.remove();
      showMessage("🗑️ Your task is deleted!");
    });

    li.querySelector(".update").addEventListener("click", function () {
    console.log("ok");

    const searchInput = document.createElement("input");
    searchInput.type = "text";
    searchInput.placeholder = " ✍️ Write the text and update Here";
    searchInput.className = "form-control mt-2";
    searchInput.id = "searchInput";

    const doneBtn = document.createElement("button");
    doneBtn.textContent = "Done";
    doneBtn.className = "btn btn-success mt-2";
    doneBtn.id = "doneBtn";

    const updatediv=document.querySelector(".updatediv");
    updatediv.appendChild(searchInput);
    updatediv.appendChild(doneBtn); 
  });


  document.getElementById("doneBtn").addEventListener("click",function(){

  console.log(  "done...");
  });



    document.getElementById("taskList").appendChild(li);
    taskInput.value = "";
  }
  else{
    showMessage("🙏 Please Enter your Work....")`;`
  }
});



function showMessage(msg) {
  const msgBox = document.createElement("div");
  msgBox.className = "alert alert-info mt-4 text-center fw-bold";
  msgBox.innerText = msg;

  document.querySelector(".todo-card").appendChild(msgBox);

  setTimeout(() => {
    msgBox.remove();
  }, 1000);
}

