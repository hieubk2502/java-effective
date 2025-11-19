package com.dev.forkjoin;

import com.dev.util.DataSet;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.ForkJoinTask;
import java.util.concurrent.RecursiveTask;
import java.util.stream.Collectors;

import static com.dev.util.CommonUtil.delay;
import static com.dev.util.CommonUtil.stopWatch;
import static com.dev.util.LoggerUtil.log;

public class ForkJoinUsingRecursion extends RecursiveTask<List<String>> {

    List<String> inputString;

    public ForkJoinUsingRecursion(List<String> input) {
        this.inputString = input;
    }

    public static void main(String[] args) {
        stopWatch.start();

        List<String> result = new ArrayList<>();
        List<String> nameInput = DataSet.namesList();

        ForkJoinPool forkJoinPool = new ForkJoinPool();

        ForkJoinUsingRecursion forkJoinUsingRecursion = new ForkJoinUsingRecursion(nameInput);
        result = forkJoinPool.invoke(forkJoinUsingRecursion);

        stopWatch.stop();
        log("Final result: " + result);
        log("Total calculate time: " + stopWatch.getTime());

    }


    public static String addNameLengthTransform(String name) {
        delay(500);
        return name.length() + "-" + name;
    }

    @Override
    protected List<String> compute() {

        if (inputString.size() <= 1) {
            return inputString.stream().map(ForkJoinUsingRecursion::addNameLengthTransform).collect(Collectors.toList());
        }

        int mid = inputString.size() / 2;
        ForkJoinTask<List<String>> leftInputString = new ForkJoinUsingRecursion(inputString.subList(0, mid))
                .fork(); // using different worker thread in fork join pool common, default work thread  = cores in machine
                        // if worker thread in pool is full -> it will wait until have idle worker thread

        inputString = inputString.subList(mid, inputString.size());
        List<String> rightResult = compute(); // using current thread
        List<String> leftResult = leftInputString.join();

        log(rightResult.toString());

        if (!rightResult.isEmpty()) {
            leftResult.addAll(rightResult);
        }
        log(leftResult.toString());
        return leftResult;
    }
}
