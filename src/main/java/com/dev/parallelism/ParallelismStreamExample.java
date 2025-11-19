package com.dev.parallelism;

import com.dev.util.DataSet;

import java.util.List;
import java.util.stream.Collectors;

import static com.dev.util.CommonUtil.delay;
import static com.dev.util.CommonUtil.stopWatch;

public class ParallelismStreamExample {

    public static void main(String[] args) {

        List<String> nameList = DataSet.namesList();
        ParallelismStreamExample example = new ParallelismStreamExample();


        stopWatch.start();
        List<String> nameTransformList =  example.stringTransform(nameList);
        System.out.println(nameTransformList);
        stopWatch.stop();

        System.out.println(stopWatch.getTime());

    }

    public List<String> stringTransform(List<String> inputList) {
        return inputList
                .parallelStream()
                .map(this::addNameLengthTransform)
                .collect(Collectors.toList());
    }


    private String addNameLengthTransform(String name) {
        delay(500);
        return name.length() +"-" + name;
    }

}
