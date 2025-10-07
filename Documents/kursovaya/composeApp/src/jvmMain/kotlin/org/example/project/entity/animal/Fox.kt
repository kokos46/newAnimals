package org.example.project.entity.animal

class Fox : LabAnimal(){
    override fun get_older() {
        if (getAge() >= 15){
            println("Max age")
            return
        }
        setAge((getAge() + 1).toShort())
    }
}