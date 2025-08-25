package com.version_1.inheritanceapp

class Offspring: Secondary(), Archery,Singer {

    override fun role () {
        super.role()
        println("Become best archer in the world & Best singer in the world")

    }
}