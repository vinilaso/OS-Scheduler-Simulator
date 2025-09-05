package jvv.ifsc.osscheduler;

import jvv.ifsc.osscheduler.abs.Process;
import jvv.ifsc.osscheduler.abs.Scheduler;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.stream.Collectors;

public class Simulator {

	private static final int NUM_PROCESSOS = 100;
	private static final int MIN_TEMPO_EXEC = 50;
	private static final int MAX_TEMPO_EXEC = 100;
	
	public static void main(String[] args) {
		
		// Aqui eu gero a lista de processos que vou utilizar nos testes
		List<Process> originalProcesses = createProcesses();
		
		Scheduler scheduler = new Scheduler();
		
		System.out.println("Iniciando a simulação de escalonadores com " + NUM_PROCESSOS + " processos.");
		System.out.println("Tempo de execução de cada processo: entre " + MIN_TEMPO_EXEC + " e " + MAX_TEMPO_EXEC + " ciclos de CPU.\n");
		
		// FCFS
		List<Process> FCFSProcesses = cloneProcessList(originalProcesses);
		scheduler.executeFCFS(FCFSProcesses);
		showResults("FCFS (First-Come, First-Served)", FCFSProcesses);
		
		// SJF
		List<Process> SJFProcesses = cloneProcessList(originalProcesses);
		scheduler.executeSJF(SJFProcesses);
		showResults("SJF (Shortest Job First)", SJFProcesses);
		
		// RR - Quantum: 5
		List<Process> RR5Processes = cloneProcessList(originalProcesses);
		scheduler.executeRR(RR5Processes, 5);
		showResults("Round-Robin (Quantum = 5)", RR5Processes);
		
		// RR - Quantum: 10
		List<Process> RR10Processes = cloneProcessList(originalProcesses);
		scheduler.executeRR(RR10Processes, 10);
		showResults("Round-Robin (Quantum = 10)", RR10Processes);
		
		// RR - Quantum: 20
		List<Process> RR20Processes = cloneProcessList(originalProcesses);
		scheduler.executeRR(RR20Processes, 20);
		showResults("Round-Robin (Quantum = 20)", RR20Processes);
	}
	
	private static List<Process> createProcesses() {
		List<Process> processes = new ArrayList<Process>();
		Random rand = new Random();
		
		for (int i = 0; i < NUM_PROCESSOS; i++) {
			// Aqui eu pego um tempo de execução aleatório entre o tempo mínimo e máximo.
			int executionTime = rand.nextInt(MAX_TEMPO_EXEC - MIN_TEMPO_EXEC + 1) + MIN_TEMPO_EXEC;
			processes.add(new Process(i + 1, executionTime));
		}
		
		return processes;
	}
	
	private static List<Process> cloneProcessList(List<Process> originalProcesses) {
		return originalProcesses
				.stream()
				.map(Process::clone)
				.collect(Collectors.toList());
	}
	
	private static void showResults(String algorithm, List<Process> processes) {
		double totalTurnaroundTime = 0;
		double totalWaitingTime = 0;
		
		for (Process p : processes) {
			totalTurnaroundTime += p.getTurnaroundTime();
			totalWaitingTime += p.getWaitingTime();
		}
		
		double turnaroundAvg = totalTurnaroundTime / processes.size();
		double waitingTimeAvg = totalWaitingTime / processes.size();
		
        System.out.println("=====================================================");
        System.out.println("Resultados para o algoritmo: " + algorithm);
        System.out.println("-----------------------------------------------------");
        System.out.printf("Tempo de Turnaround Médio: %.2f ciclos de CPU\n", turnaroundAvg);
        System.out.printf("Tempo de Espera Médio:     %.2f ciclos de CPU\n", waitingTimeAvg);
        System.out.println("=====================================================\n");
	}
}
