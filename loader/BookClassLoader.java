package loader;

import java.io.*;

public class BookClassLoader extends ClassLoader{

    private final String classDir;

    public BookClassLoader(String classDir) {
        this.classDir = classDir;
    }

    @Override
    protected Class<?> findClass(String name) throws ClassNotFoundException {
        String path = classDir + "/" + name.replace('.', '/') + ".class";

        try {
            byte[] bytes = loaderClassBytes(path);
            return defineClass(name, bytes, 0, bytes.length);
        } catch (Exception e) {
            throw new ClassNotFoundException(name);
        }
    }

    private byte[] loaderClassBytes(String path) throws Exception {
        InputStream is = new FileInputStream(path);
        ByteArrayOutputStream bos = new ByteArrayOutputStream();

        int len;
        byte[] buffer = new byte[1024];
        while ((len = is.read(buffer)) != -1) {
            bos.write(buffer, 0, len);
        }
        is.close();
        return bos.toByteArray();
    }
}
