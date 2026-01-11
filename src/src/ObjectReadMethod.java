package src;

import org.w3c.dom.Element;
import org.xml.sax.SAXException;
import src.app.SoftwareProduct;


import javax.xml.parsers.ParserConfigurationException;
import java.io.IOException;

public interface ObjectReadMethod {
    public SoftwareProduct deserialize(Element node) throws ParserConfigurationException, IOException, SAXException;
}
