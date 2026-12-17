package com.sargis.khlopuzyan.interview_2027.anonymous_class_vs_lambda_expression

abstract class AnyAbstractClass {

    val x: Int = 10
    abstract val y: Int

    abstract fun anyAbstractFunction(): String

    fun anyFunction(): String {
        return "anyFunction"
    }
}

interface AnyInterface {

    //    val x: Int = 10 // error
    abstract val y: Int

    abstract fun anyAbstractFunction(): String

    fun anyFunction(): String {
        return "anyFunction"
    }
}