package br.com.tigastech;

public class TesteTigasUtils {

	public static void main(String[] args) {
		
		TigasUtils.imprimirBannerAnimado(100);
		
		String mensagem = "TigasTech OS v1.0 INICIALIZADO. ACESSO PERMITIDO.";
		
		TigasUtils.imprimirLento(mensagem, 50);
	}

}
