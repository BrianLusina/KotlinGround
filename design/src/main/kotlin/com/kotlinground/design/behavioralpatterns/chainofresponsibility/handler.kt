package com.kotlinground.design.behavioralpatterns.chainofresponsibility

data class Request(val email: String, val question: String) {
    // Stubbed to return a constant to keep the example focused on the chain of handlers
    @Suppress("FunctionOnlyReturningConstant")
    fun isKnownEmail(): Boolean {
        return true
    }

    @Suppress("FunctionOnlyReturningConstant")
    fun isFromJuniorDev(): Boolean {
        return false
    }
}

data class Response(val answer: String)

// This is the incorrect implementation of what we want to achieve
fun handleRequest(r: Request) {
    // Validate
    if (r.email.isEmpty() || r.question.isEmpty()) {
        return
    }

    // Authenticate
    // Make sure that you know whos is this user
    if (r.isKnownEmail()) {
        return
    }

    // Authorize
    // Requests from juniors are automatically ignored by architects
    if (r.isFromJuniorDev()) {
        return
    }

    println("I don't know. Did you check StackOverflow?")
}

val authentication = fun(next: Handler) = fun(request: Request): Response {
    require(request.isKnownEmail()) { "Unknown email: ${request.email}" }
    return next(request)
}

val basicValidation = fun(next: Handler) = fun(request: Request): Response {
    require(request.email.isNotEmpty() && request.question.isNotEmpty()) { "Email and question must not be empty" }
    return next(request)
}

val finalResponse = fun() = fun(@Suppress("UnusedParameter") request: Request): Response {
    return Response("I don't know")
}

typealias Handler = (request: Request) -> Response

fun main() {
    val req = Request(
        "developer@company.com",
        "Why do we need Software Architects?"
    )

    val chain = basicValidation(authentication(finalResponse()))

    val res = chain(req)

    println(res)
}
