import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

public class PericiaDigital {
    public static void main(String[] args) {
        // Digite aqui o caminho do print que você baixou do WhatsApp
        File arquivoImagem = new File("C:/Users/Elias/Downloads/print_do_renan.jpg");
        
        try (FileInputStream fis = new FileInputStream(arquivoImagem)) {
            System.out.println("====== AUDITORIA DE METADADOS ======");
            System.out.println("Tamanho do arquivo: " + arquivoImagem.length() + " bytes");
            System.out.println("Caminho do Log: " + arquivoImagem.getAbsolutePath());
            
            // Lendo os primeiros bytes mágicos do cabeçalho binário
            byte[] cabecalho = new byte[10];
            fis.read(cabecalho);
            
            System.out.print("Assinatura Binária (Hex): ");
            for (byte b : cabecalho) {
                System.out.format("%02X ", b);
            }
            System.out.println("\n====================================");
            
        } catch (IOException e) {
            System.out.println("Erro técnico de I/O (Arquivo não encontrado ou bloqueado pelo SO): " + e.getMessage());
        }
    }
}
