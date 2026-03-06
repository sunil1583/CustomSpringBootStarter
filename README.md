# CustomSpringBootStarter

Created Spring boot starter for 
* Logging on startup - This can be extend by adding more configuration that one want to pass through filter
* Fetch Jason list of response from external REST endpoint. This can be extended to implement your own REST endpoints and fetch operations

Using Spring boot starter, you can build your own starter modules that can be added as dependency in your project using maven or gradle

http://localhost:8082/todos/findAll : This will call JASON rest endpoint using Rest Client into your application and can be process further

