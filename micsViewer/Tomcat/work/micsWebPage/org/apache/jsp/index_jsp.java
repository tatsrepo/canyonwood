package org.apache.jsp;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.jsp.*;

public final class index_jsp extends org.apache.jasper.runtime.HttpJspBase
    implements org.apache.jasper.runtime.JspSourceDependent {

  private static java.util.Vector _jspx_dependants;

  static {
    _jspx_dependants = new java.util.Vector(1);
    _jspx_dependants.add("/WEB-INF/crystal-tags-reportviewer.tld");
  }

  private org.apache.jasper.runtime.TagHandlerPool _jspx_tagPool_crviewer_viewer_viewerName_reportSourceVar_reportSourceType_printMode_left_isOwnPage_hyperlinkTarget_displayToolbarZoomList_displayToolbarViewList_displayToolbarToggleTreeButton_displayToolbarRefreshButton_displayToolbarPrintButton_displayToolbarPageNavigationButtons_displayToolbarFindPageButton_displayToolbarFindButton_displayToolbarExportButton_displayToolbarCrystalLogo_displayPage_displayGroupTree_allowParameterPrompting;
  private org.apache.jasper.runtime.TagHandlerPool _jspx_tagPool_crviewer_report_reportName_nobody;

  public java.util.List getDependants() {
    return _jspx_dependants;
  }

  public void _jspInit() {
    _jspx_tagPool_crviewer_viewer_viewerName_reportSourceVar_reportSourceType_printMode_left_isOwnPage_hyperlinkTarget_displayToolbarZoomList_displayToolbarViewList_displayToolbarToggleTreeButton_displayToolbarRefreshButton_displayToolbarPrintButton_displayToolbarPageNavigationButtons_displayToolbarFindPageButton_displayToolbarFindButton_displayToolbarExportButton_displayToolbarCrystalLogo_displayPage_displayGroupTree_allowParameterPrompting = org.apache.jasper.runtime.TagHandlerPool.getTagHandlerPool(getServletConfig());
    _jspx_tagPool_crviewer_report_reportName_nobody = org.apache.jasper.runtime.TagHandlerPool.getTagHandlerPool(getServletConfig());
  }

  public void _jspDestroy() {
    _jspx_tagPool_crviewer_viewer_viewerName_reportSourceVar_reportSourceType_printMode_left_isOwnPage_hyperlinkTarget_displayToolbarZoomList_displayToolbarViewList_displayToolbarToggleTreeButton_displayToolbarRefreshButton_displayToolbarPrintButton_displayToolbarPageNavigationButtons_displayToolbarFindPageButton_displayToolbarFindButton_displayToolbarExportButton_displayToolbarCrystalLogo_displayPage_displayGroupTree_allowParameterPrompting.release();
    _jspx_tagPool_crviewer_report_reportName_nobody.release();
  }

  public void _jspService(HttpServletRequest request, HttpServletResponse response)
        throws java.io.IOException, ServletException {

    JspFactory _jspxFactory = null;
    PageContext pageContext = null;
    HttpSession session = null;
    ServletContext application = null;
    ServletConfig config = null;
    JspWriter out = null;
    Object page = this;
    JspWriter _jspx_out = null;
    PageContext _jspx_page_context = null;


    try {
      _jspxFactory = JspFactory.getDefaultFactory();
      response.setContentType("text/html; charset=UTF-8");
      pageContext = _jspxFactory.getPageContext(this, request, response,
      			null, true, 8192, true);
      _jspx_page_context = pageContext;
      application = pageContext.getServletContext();
      config = pageContext.getServletConfig();
      session = pageContext.getSession();
      out = pageContext.getOut();
      _jspx_out = out;

      out.write("\r\n");
      out.write("\r\n");
      out.write("<html>\r\n");
      out.write("<head>\r\n");
      out.write("<title>MICS Rreport View</title>\r\n");
      out.write("</head>\r\n");
      out.write("<body bgcolor=\"#ffffff\">\r\n");

  String rpt = request.getParameter("rpt");
  if (rpt == null)
	rpt = (String) session.getAttribute("rpt");
  else
	session.setAttribute("rpt", rpt);
  String path = null;
  if (rpt == null)
	path = "/reports/TableCodes.rpt";
  else
	path = "/reports/" + rpt + ".rpt";

      out.write('\r');
      out.write('\n');
      //  crviewer:viewer
      com.crystaldecisions.report.web.viewer.taglib.ViewerTag _jspx_th_crviewer_viewer_0 = (com.crystaldecisions.report.web.viewer.taglib.ViewerTag) _jspx_tagPool_crviewer_viewer_viewerName_reportSourceVar_reportSourceType_printMode_left_isOwnPage_hyperlinkTarget_displayToolbarZoomList_displayToolbarViewList_displayToolbarToggleTreeButton_displayToolbarRefreshButton_displayToolbarPrintButton_displayToolbarPageNavigationButtons_displayToolbarFindPageButton_displayToolbarFindButton_displayToolbarExportButton_displayToolbarCrystalLogo_displayPage_displayGroupTree_allowParameterPrompting.get(com.crystaldecisions.report.web.viewer.taglib.ViewerTag.class);
      _jspx_th_crviewer_viewer_0.setPageContext(_jspx_page_context);
      _jspx_th_crviewer_viewer_0.setParent(null);
      _jspx_th_crviewer_viewer_0.setDisplayGroupTree(false);
      _jspx_th_crviewer_viewer_0.setViewerName("ReportViewer");
      _jspx_th_crviewer_viewer_0.setReportSourceType("reportingComponent");
      _jspx_th_crviewer_viewer_0.setReportSourceVar(path);
      _jspx_th_crviewer_viewer_0.setAllowParameterPrompting(true);
      _jspx_th_crviewer_viewer_0.setPrintMode("ActiveX");
      _jspx_th_crviewer_viewer_0.setDisplayToolbarExportButton(true);
      _jspx_th_crviewer_viewer_0.setDisplayToolbarFindButton(true);
      _jspx_th_crviewer_viewer_0.setDisplayToolbarFindPageButton(true);
      _jspx_th_crviewer_viewer_0.setDisplayToolbarPageNavigationButtons(true);
      _jspx_th_crviewer_viewer_0.setDisplayToolbarPrintButton(true);
      _jspx_th_crviewer_viewer_0.setDisplayToolbarRefreshButton(true);
      _jspx_th_crviewer_viewer_0.setDisplayToolbarZoomList(true);
      _jspx_th_crviewer_viewer_0.setIsOwnPage(true);
      _jspx_th_crviewer_viewer_0.setHyperlinkTarget("_self");
      _jspx_th_crviewer_viewer_0.setDisplayToolbarCrystalLogo(false);
      _jspx_th_crviewer_viewer_0.setDisplayPage(true);
      _jspx_th_crviewer_viewer_0.setDisplayToolbarToggleTreeButton(false);
      _jspx_th_crviewer_viewer_0.setDisplayToolbarViewList(false);
      _jspx_th_crviewer_viewer_0.setLeft(10);
      int _jspx_eval_crviewer_viewer_0 = _jspx_th_crviewer_viewer_0.doStartTag();
      if (_jspx_eval_crviewer_viewer_0 != javax.servlet.jsp.tagext.Tag.SKIP_BODY) {
        if (_jspx_eval_crviewer_viewer_0 != javax.servlet.jsp.tagext.Tag.EVAL_BODY_INCLUDE) {
          out = _jspx_page_context.pushBody();
          _jspx_th_crviewer_viewer_0.setBodyContent((javax.servlet.jsp.tagext.BodyContent) out);
          _jspx_th_crviewer_viewer_0.doInitBody();
        }
        do {
          out.write('\r');
          out.write('\n');
          out.write('	');
          //  crviewer:report
          com.crystaldecisions.report.web.viewer.taglib.ReportTag _jspx_th_crviewer_report_0 = (com.crystaldecisions.report.web.viewer.taglib.ReportTag) _jspx_tagPool_crviewer_report_reportName_nobody.get(com.crystaldecisions.report.web.viewer.taglib.ReportTag.class);
          _jspx_th_crviewer_report_0.setPageContext(_jspx_page_context);
          _jspx_th_crviewer_report_0.setParent((javax.servlet.jsp.tagext.Tag) _jspx_th_crviewer_viewer_0);
          _jspx_th_crviewer_report_0.setReportName(path);
          int _jspx_eval_crviewer_report_0 = _jspx_th_crviewer_report_0.doStartTag();
          if (_jspx_th_crviewer_report_0.doEndTag() == javax.servlet.jsp.tagext.Tag.SKIP_PAGE)
            return;
          _jspx_tagPool_crviewer_report_reportName_nobody.reuse(_jspx_th_crviewer_report_0);
          out.write('\r');
          out.write('\n');
          int evalDoAfterBody = _jspx_th_crviewer_viewer_0.doAfterBody();
          if (evalDoAfterBody != javax.servlet.jsp.tagext.BodyTag.EVAL_BODY_AGAIN)
            break;
        } while (true);
        if (_jspx_eval_crviewer_viewer_0 != javax.servlet.jsp.tagext.Tag.EVAL_BODY_INCLUDE)
          out = _jspx_page_context.popBody();
      }
      if (_jspx_th_crviewer_viewer_0.doEndTag() == javax.servlet.jsp.tagext.Tag.SKIP_PAGE)
        return;
      _jspx_tagPool_crviewer_viewer_viewerName_reportSourceVar_reportSourceType_printMode_left_isOwnPage_hyperlinkTarget_displayToolbarZoomList_displayToolbarViewList_displayToolbarToggleTreeButton_displayToolbarRefreshButton_displayToolbarPrintButton_displayToolbarPageNavigationButtons_displayToolbarFindPageButton_displayToolbarFindButton_displayToolbarExportButton_displayToolbarCrystalLogo_displayPage_displayGroupTree_allowParameterPrompting.reuse(_jspx_th_crviewer_viewer_0);
      out.write("\r\n");
      out.write("</body>\r\n");
      out.write("</html>\r\n");
    } catch (Throwable t) {
      if (!(t instanceof SkipPageException)){
        out = _jspx_out;
        if (out != null && out.getBufferSize() != 0)
          out.clearBuffer();
        if (_jspx_page_context != null) _jspx_page_context.handlePageException(t);
      }
    } finally {
      if (_jspxFactory != null) _jspxFactory.releasePageContext(_jspx_page_context);
    }
  }
}
