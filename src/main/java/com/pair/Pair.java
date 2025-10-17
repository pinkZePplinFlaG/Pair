package com.pair;

public class Pair<L, R>{
    private L left;
    private R right;

    public Pair(L left, R right){
        this.left = left;
        this.right = right;
    }

    public L getLeft(){
        return this.left;
    }

    public R getRight(){
        return this.right;
    }
}//        export JAVA_HOME=/usr/lib/jvm/java-8-openjdk-amd64/jre/bin/java
///usr/lib/jvm/java-8-openjdk-amd64/jre/bin/java