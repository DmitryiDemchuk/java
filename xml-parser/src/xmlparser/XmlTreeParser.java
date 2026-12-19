package xmlparser;

import java.io.IOException;
import java.io.InputStream;
import javax.swing.tree.DefaultMutableTreeNode;
import javax.xml.XMLConstants;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.xml.sax.SAXException;
import org.xml.sax.SAXParseException;
import org.xml.sax.helpers.DefaultHandler;

class XmlTreeParser {
    static DefaultMutableTreeNode parse(InputStream input)
            throws ParserConfigurationException, IOException, SAXException {
        var factory = DocumentBuilderFactory.newDefaultInstance();
        factory.setFeature(XMLConstants.FEATURE_SECURE_PROCESSING, true);
        factory.setFeature("http://apache.org/xml/features/disallow-doctype-decl", true);
        factory.setAttribute(XMLConstants.ACCESS_EXTERNAL_DTD, "");
        factory.setAttribute(XMLConstants.ACCESS_EXTERNAL_SCHEMA, "");
        factory.setCoalescing(true);

        var builder = factory.newDocumentBuilder();
        builder.setErrorHandler(new DefaultHandler() {
            @Override
            public void fatalError(SAXParseException exception) throws SAXException {
                throw exception;
            }
        });
        return createTree(builder.parse(input).getDocumentElement());
    }

    private static DefaultMutableTreeNode createTree(Element element) throws SAXException {
        if (element.hasAttributes()) {
            throw new SAXException("XML должен быть без атрибутов. Найдены атрибуты у тега " + element.getTagName() + ".");
        }
        var treeNode = new DefaultMutableTreeNode(element.getTagName());
        for (Node child = element.getFirstChild(); child != null; child = child.getNextSibling()) {
            if (child instanceof Element childElement) {
                treeNode.add(createTree(childElement));
            } else if (child.getNodeType() == Node.TEXT_NODE && !child.getNodeValue().isBlank()) {
                treeNode.add(new DefaultMutableTreeNode("Текст: " + child.getNodeValue().strip(), false));
            }
        }
        return treeNode;
    }
}
