import java.io.*;

/**
 * Клас для шифрування та дешифрування символьних потоків
 * Використовує FilterOutputStream та FilterInputStream
 */
public class EncryptionFilter {
    private char keyChar;
    
    public EncryptionFilter(char keyChar) {
        this.keyChar = keyChar;
    }
    
    /**
     * Шифрує дані з вхідного потоку та записує у вихідний
     * @param inputPath шлях до вхідного файлу
     * @param outputPath шлях до вихідного файлу
     * @return true якщо шифрування успішне
     */
    public boolean encryptFile(String inputPath, String outputPath) {
        try (FileInputStream fis = new FileInputStream(inputPath);
             FileOutputStream fos = new FileOutputStream(outputPath);
             EncryptionOutputStream eos = new EncryptionOutputStream(fos, keyChar)) {
            
            int data;
            while ((data = fis.read()) != -1) {
                eos.write(data);
            }
            return true;
        } catch (IOException e) {
            System.err.println("Помилка при шифруванні: " + e.getMessage());
            return false;
        }
    }
    
    /**
     * Дешифрує дані з вхідного потоку та записує у вихідний
     * @param inputPath шлях до зашифрованого файлу
     * @param outputPath шлях до розшифрованого файлу
     * @return true якщо дешифрування успішне
     */
    public boolean decryptFile(String inputPath, String outputPath) {
        try (FileInputStream fis = new FileInputStream(inputPath);
             DecryptionInputStream dis = new DecryptionInputStream(fis, keyChar);
             FileOutputStream fos = new FileOutputStream(outputPath)) {
            
            int data;
            while ((data = dis.read()) != -1) {
                fos.write(data);
            }
            return true;
        } catch (IOException e) {
            System.err.println("Помилка при дешифруванні: " + e.getMessage());
            return false;
        }
    }
}

/**
 * Клас для шифрування при записі
 */
class EncryptionOutputStream extends FilterOutputStream {
    private char keyChar;
    
    public EncryptionOutputStream(OutputStream out, char keyChar) {
        super(out);
        this.keyChar = keyChar;
    }
    
    @Override
    public void write(int b) throws IOException {
        int encrypted = (b + (int)keyChar) % 256;
        super.write(encrypted);
    }
}


/**
 * Клас для дешифрування при читанні
 */
class DecryptionInputStream extends FilterInputStream {
    private char keyChar;
    
    public DecryptionInputStream(InputStream in, char keyChar) {
        super(in);
        this.keyChar = keyChar;
    }
    
    @Override
    public int read() throws IOException {
        int data = super.read();
        if (data == -1) return -1;
        // Дешифрування: віднімаємо ключ
        int decrypted = (data - (int)keyChar + 256) % 256;
        return decrypted;
    }
}

