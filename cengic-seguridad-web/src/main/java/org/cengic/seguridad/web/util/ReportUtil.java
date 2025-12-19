package org.cengic.seguridad.web.util;

import java.io.InputStream;
import java.io.OutputStream;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletResponse;


import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import net.sf.jasperreports.engine.JRDataSource;
import net.sf.jasperreports.engine.JasperExportManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;
import net.sf.jasperreports.engine.util.JRLoader;

public class ReportUtil {

private static final Logger log = LoggerFactory.getLogger(ReportUtil.class);
	
	private static final String RUTA_REPORTES = "/reportes/";

	public static void generarPDF(String nombreEntrada, 
									Map<String, Object> params, 
									Collection<?> collection,
									String nombreSalida, HttpServletResponse response) {
		try {
			Map<String, Object> mapParams = params;
			InputStream jasperStream = ReportUtil.class.getResourceAsStream(RUTA_REPORTES + nombreEntrada);
			if (mapParams == null) {
				mapParams = new HashMap<>();
			}
			JasperReport jasperReport = (JasperReport) JRLoader.loadObject(jasperStream);
			JRDataSource jrDataSource = new JRBeanCollectionDataSource(collection, false);
			JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, mapParams, jrDataSource);

			response.setHeader("Content-Disposition", "attachment; filename=\"" + nombreSalida + "\"");
			response.setContentType("application/pdf; name=\"" + nombreSalida + "\"");

			try (OutputStream outStream = response.getOutputStream()) {
				JasperExportManager.exportReportToPdfStream(jasperPrint, outStream);
			}
		} catch (Exception e) {
			log.error(e.getMessage(), e);
		}

	}

//	public static void generarXLS(String nombreEntrada, 
//									Map<String, Object> parVars, 
//									String nombreSalida,
//									HttpServletResponse response) {
//		try {
//			Map<String, Object> vars = parVars;
//			InputStream excelStream = ReportUtil.class.getResourceAsStream(RUTA_REPORTES + nombreEntrada);
//			
//			if (vars == null) {
//				vars = new HashMap<>();
//			}
//
//			Context context = new Context();
//
//			for (Map.Entry<String, Object> var : vars.entrySet()) {
//				String key = var.getKey();
//				Object value = var.getValue();
//				context.putVar(key, value);
//			}
//
//			response.setCharacterEncoding("utf-8");
//			response.setContentType("application/vnd.ms-excel");
//			response.setHeader("Content-Disposition", "attachment; filename=\"" + nombreSalida);
//
//			try (OutputStream outStream = response.getOutputStream()) {
//				Transformer transformer = TransformerFactory.createTransformer(excelStream, outStream);
//				AreaBuilder areaBuilder = new XlsCommentAreaBuilder(transformer);
//				List<Area> xlsAreaList = areaBuilder.build();
//				Area xlsArea = null;
//				if (!xlsAreaList.isEmpty()) {
//					xlsArea = xlsAreaList.get(0);
//				}
//				
//				JexlExpressionEvaluator evaluator = (JexlExpressionEvaluator) transformer.getTransformationConfig().getExpressionEvaluator();
//				Map<String, Object> functionMap = new HashMap<>();
//				functionMap.put("stringUtil", new StringUtil());
//				evaluator.getJexlEngine().setFunctions(functionMap);
//				xlsArea.applyAt(new CellRef("Hoja!A1"), context);
//				xlsArea.processFormulas();
//				transformer.write();
//				
//				JxlsHelper.getInstance().processTemplate(excelStream, outStream, context);
//			}
//		} catch (Exception e) {
//			log.error(e.getMessage(), e);
//		}
//	}
	
}
