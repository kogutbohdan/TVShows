package com.example.myapplication.my_packets

interface TypeForm {
    val isLogin: Boolean
    val buttonText: String
    val linkText: String

    fun onClick(setError:()-> Unit): Unit
    fun change(switch:(typeForm: TypeForm)-> Unit): Unit
}


class LoginForm : TypeForm{
    override val isLogin=true
    override val buttonText="Login"
    override val linkText="Don't have an account? Register"
    override fun onClick(setError:()-> Unit) {


    }

    override fun change(switch: (typeForm: TypeForm) -> Unit) {
        switch(RegisterForm())
    }
}

class RegisterForm: TypeForm{
    override val isLogin=false
    override val buttonText="Register"
    override val linkText="Already have an account? Login"

    override fun onClick(setError:()-> Unit) {

    }

    override fun change(switch: (typeForm: TypeForm) -> Unit) {
        switch(LoginForm())
    }
}