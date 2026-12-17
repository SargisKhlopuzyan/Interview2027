package com.sargis.khlopuzyan.interview_2027.anonymous_class_vs_lambda_expression

private fun main() {
    val anonymousClass1 = object : AnyAbstractClass() {
        var x3: Int = 0
        fun printX() {
            println("AnonymousClass1 - x = $x")
            println("AnonymousClass1 - this = $this")
        }

        override val y: Int
            get() = x * x3

        override fun anyAbstractFunction(): String {
            return "${x * x3}"
        }
    }

    val anonymousClass2 = object : AnyInterface {
        var x: Int = 0
        fun printX() {
            println("AnonymousClass2 - x = $x")
        }

        override val y: Int
            get() = x * x

        override fun anyAbstractFunction(): String {
            return "$x"
        }
    }
}