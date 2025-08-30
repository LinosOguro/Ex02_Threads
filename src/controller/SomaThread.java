package controller;

public class SomaThread extends Thread {
	private int[] linha;
	private int idLinha;

	public SomaThread(int[] linha, int idLinha) {
		this.linha = linha;
		this.idLinha = idLinha;
	}

	public void run() {
        int soma = 0;
        for (int valor : linha) {
            soma += valor;
        }
        int tid = (int) threadId();
        System.out.println("#" + tid + " ==> Linha " + idLinha + " = " + soma);
    }

}
