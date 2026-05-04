<%@page contentType="text/html; charset=UTF-8"%>
<%@taglib uri="/crystal-tags-reportviewer.tld" prefix="crviewer"%>
<html>
<head>
<title>MICS Rreport View</title>
</head>
<body bgcolor="#ffffff">
<%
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
%>
<crviewer:viewer
	displayGroupTree="false"
	viewerName="ReportViewer"
	reportSourceType="reportingComponent"
	reportSourceVar="<%=path%>"
	allowParameterPrompting="true"
	printMode="ActiveX"
	displayToolbarExportButton="true"
	displayToolbarFindButton="true"
	displayToolbarFindPageButton="true"
	displayToolbarPageNavigationButtons="true"
	displayToolbarPrintButton="true"
	displayToolbarRefreshButton="true"
	displayToolbarZoomList="true"
	isOwnPage="true"
	hyperlinkTarget="_self"
	displayToolbarCrystalLogo="false"
	displayPage="true"
	displayToolbarToggleTreeButton="false"
	displayToolbarViewList="false"
	left="10">
	<crviewer:report reportName="<%=path%>"/>
</crviewer:viewer>
</body>
</html>
