// ElementType.java 
// This file contains generated code and will be overwritten when you rerun code generation.

package com.altova.xml;


public class ElementType extends TypeBase {

	public ElementType(org.w3c.dom.Node init) {
		super(init);
	}
	
	public void declareNamespace( String prefix, String nsURI ) throws Exception {
		if (nsURI == null || nsURI.length() == 0)
			throw new Exception("declareNamespace requires non-empty namespaceURI.");
		String localName = "xmlns";
		if (prefix != null && prefix.length() > 0)
			localName = localName + ":" + prefix;

		XmlTreeOperations.setAttribute(node, "http://www.w3.org/2000/xmlns/", localName, "",  nsURI);
	}
}
