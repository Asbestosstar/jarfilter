package com.asbestosstar.jarfilter;

import java.io.IOException;
import java.util.Enumeration;
import java.util.jar.JarEntry;
import java.util.jar.JarFile;

public class JarFilter {

	public JarFilter() {
		// TODO Auto-generated constructor stub
	}

	public static void main(String[] args) {
		String jar_name = args[0];
		String filter = "";
		if (args.length > 1) {
			filter = args[1].replace(".", "/");
		}
		try {
			JarFile jar = new JarFile(jar_name);
			Enumeration<JarEntry> entries = jar.entries();
			while (entries.hasMoreElements()) {
				JarEntry entry = entries.nextElement();
				String entryName = entry.getName();
				if (entryName.endsWith(".class") && entryName.contains(filter)) {
					System.out.println(entryName);
				}
			}
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

}
