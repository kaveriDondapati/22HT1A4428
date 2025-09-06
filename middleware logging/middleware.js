const express=require("express");
const app=express();

app.use((req,res,next)=>{
    const start = Date.now();

    res.on("finish",()=>){
        const duration=Date.now()-start;
        console.log(`[${new Date().toISOString()}]${req.method}${req.originalUrl}-${res.statusCode}(${duration}ms)`);
    });
    next();
});
app.get("/",(req,res)=>){
    res.send("Hello, Middleware Logging!");
};
app.listen(3000,()=>
console.log("Server running on port 3000"));
