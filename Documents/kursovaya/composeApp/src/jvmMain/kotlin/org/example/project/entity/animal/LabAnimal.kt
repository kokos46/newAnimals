package org.example.project.entity.animal

abstract class LabAnimal {
    private var x: Int = 0
    private var y: Int = 0
    private var direction: Short = 0
    private var stability: Short = 0
    private var age: Short = 0

    fun move(N: Int){

    }
    abstract fun get_older();

    fun getX(): Int{ return x }
    fun getY(): Int{ return y }
    fun getDirection(): Short{ return direction }
    fun getStability(): Short{ return stability }
    fun getAge(): Short{ return age }

    fun setX(x: Int) { this.x = x }
    fun setY(y: Int) { this.y = y }
    fun setDirection(direction: Short) { this.direction = direction }
    fun setStability(stability: Short) { this.stability = stability }
    fun setAge(age: Short) { this.age = age }
}