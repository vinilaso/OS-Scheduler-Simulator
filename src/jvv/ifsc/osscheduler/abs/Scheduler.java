package jvv.ifsc.osscheduler.abs;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class Scheduler {
	
	/**
	 * Algoritmo First-Come, First-Served (FCFS)
	 * Os processos são executados na ordem que chegam.
	 * */
	public void executeFCFS(List<Process> processes) {
		int currentTime = 0;
		for (Process p : processes) {
			currentTime += p.getTotalExecutionTime();
			p.setCompletionTime(currentTime);
			p.setRemainingTime(0);
		}
	}
	
    /**
     * Algoritmo Shortest Job First (SJF)
     * A lista de processos é ordenada pelo menor tempo de execução total antes de iniciar.
     */
	public void executeSJF(List<Process> processes) {
		List<Process> sortedProcesses = processes.stream()
				.sorted(Comparator.comparingInt(Process::getTotalExecutionTime))
				.collect(Collectors.toList());
		
		int currentTime = 0;
		for (Process p : sortedProcesses) {
			currentTime += p.getTotalExecutionTime();
			p.setCompletionTime(currentTime);
			p.setRemainingTime(0);
		}
	}
	
    /**
     * Algoritmo Round-Robin (RR)
     * Cada processo recebe uma fatia de tempo (quantum) da CPU.
     */
	public void executeRR(List<Process> processes, int quantum) {
		int currentTime = 0;
		int finishedProcesses = 0;
		int totalProcesses = processes.size();
		
		while (finishedProcesses < totalProcesses) {
			for (Process p : processes) {
				if (!p.isFinished()) {
					int executionTime = Math.min(quantum, p.getRemainingTime());
					currentTime += executionTime;
					
					p.decrementRemainingTime(executionTime);
					
					if (p.isFinished()) {
						p.setCompletionTime(currentTime);
						finishedProcesses++;
					}
				}
			}
		}
	}
}
