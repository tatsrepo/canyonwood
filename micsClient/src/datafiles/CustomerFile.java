package datafiles;

import com.borland.dx.dataset.*;

public class CustomerFile extends TableDataSet
{
	public Column			CS_CODE			= new Column();
	public Column			CS_BTITLE		= new Column();
	public Column			CS_BFNAME		= new Column();
	public Column			CS_BLNAME		= new Column();
	public Column			CS_BMNAME		= new Column();
	public Column			CS_BBIRTH		= new Column();
	public Column			CS_BADDR		= new Column();
	public Column			CS_MAILOPT		= new Column();
	public Column			CS_BNATION		= new Column();
	public Column			CS_BTIN			= new Column();
	public Column			CS_BPASSPORT	= new Column();
	public Column			CS_BTEL			= new Column();
	public Column			CS_BCELL		= new Column();
	public Column			CS_BFAX			= new Column();
	public Column			CS_BEMAIL		= new Column();
	public Column			CS_BCOMPANY		= new Column();
	public Column			CS_BPOSITION	= new Column();
	public Column			CS_BOADDR		= new Column();
	public Column			CS_BOTEL		= new Column();
	public Column			CS_BOCELL		= new Column();
	public Column			CS_BOFAX		= new Column();
	public Column			CS_BOEMAIL		= new Column();
	public Column			CS_BBANKS		= new Column();
	public Column			CS_BCARDS		= new Column();
	public Column			CS_STITLE		= new Column();
	public Column			CS_SLNAME		= new Column();
	public Column			CS_SFNAME		= new Column();
	public Column			CS_SMNAME		= new Column();
	public Column			CS_SBIRTH		= new Column();
	public Column			CS_SNATION		= new Column();
	public Column			CS_SCOMPANY		= new Column();
	public Column			CS_SPOSITION	= new Column();
	public Column			CS_SOADDR		= new Column();
	public Column			CS_SOTEL		= new Column();
	public Column			CS_SOCELL		= new Column();
	public Column			CS_SOFAX		= new Column();
	public Column			CS_SOEMAIL		= new Column();
	public Column			CS_BSIG			= new Column();
	public Column			CS_BPHOTO		= new Column();
	public Column			CS_BSIGNED		= new Column();
	public Column			CS_SSIG			= new Column();
	public Column			CS_SPHOTO		= new Column();
	public Column			CS_SSIGNED		= new Column();
	public Column			CS_COMMENT		= new Column();

// Calculated
	public Column			CS_NAME			= new Column();
	
	public CustomerFile()
	{
		super();
		CS_CODE.setColumnName("CS_CODE");
		CS_CODE.setDataType(Variant.BIGDECIMAL);
		CS_CODE.setPreferredOrdinal(0);
		CS_CODE.setServerColumnName("CS_CODE");
		CS_CODE.setSqlType(0);

		CS_BTITLE.setColumnName("CS_BTITLE");
		CS_BTITLE.setDataType(Variant.STRING);
		CS_BTITLE.setPreferredOrdinal(1);
		CS_BTITLE.setServerColumnName("CS_BTITLE");
		CS_BTITLE.setSqlType(0);

		CS_BFNAME.setColumnName("CS_BFNAME");
		CS_BFNAME.setDataType(Variant.STRING);
		CS_BFNAME.setPreferredOrdinal(2);
		CS_BFNAME.setServerColumnName("CS_BFNAME");
		CS_BFNAME.setSqlType(0);

		CS_BLNAME.setColumnName("CS_BLNAME");
		CS_BLNAME.setDataType(Variant.STRING);
		CS_BLNAME.setPreferredOrdinal(3);
		CS_BLNAME.setServerColumnName("CS_BLNAME");
		CS_BLNAME.setSqlType(0);

		CS_BMNAME.setColumnName("CS_BMNAME");
		CS_BMNAME.setDataType(Variant.STRING);
		CS_BMNAME.setPreferredOrdinal(4);
		CS_BMNAME.setServerColumnName("CS_BMNAME");
		CS_BMNAME.setSqlType(0);

		CS_BBIRTH.setColumnName("CS_BBIRTH");
		CS_BBIRTH.setDataType(Variant.TIMESTAMP);
		CS_BBIRTH.setDisplayMask("MM/dd/yyyy");
		CS_BBIRTH.setEditMask("MM/dd/yyyy");
		CS_BBIRTH.setPreferredOrdinal(5);
		CS_BBIRTH.setServerColumnName("CS_BBIRTH");
		CS_BBIRTH.setSqlType(0);

		CS_BADDR.setColumnName("CS_BADDR");
		CS_BADDR.setDataType(Variant.STRING);
		CS_BADDR.setPreferredOrdinal(6);
		CS_BADDR.setServerColumnName("CS_BADDR");
		CS_BADDR.setSqlType(0);

		CS_MAILOPT.setColumnName("CS_MAILOPT");
		CS_MAILOPT.setDataType(Variant.SHORT);
		CS_MAILOPT.setPreferredOrdinal(7);
		CS_MAILOPT.setServerColumnName("CS_MAILOPT");
		CS_MAILOPT.setSqlType(0);

		CS_BNATION.setColumnName("CS_BNATION");
		CS_BNATION.setDataType(Variant.STRING);
		CS_BNATION.setPreferredOrdinal(8);
		CS_BNATION.setServerColumnName("CS_BNATION");
		CS_BNATION.setSqlType(0);

		CS_BTIN.setColumnName("CS_BTIN");
		CS_BTIN.setDataType(Variant.STRING);
		CS_BTIN.setPreferredOrdinal(9);
		CS_BTIN.setServerColumnName("CS_BTIN");
		CS_BTIN.setSqlType(0);

		CS_BPASSPORT.setColumnName("CS_BPASSPORT");
		CS_BPASSPORT.setDataType(Variant.STRING);
		CS_BPASSPORT.setPreferredOrdinal(10);
		CS_BPASSPORT.setServerColumnName("CS_BPASSPORT");
		CS_BPASSPORT.setSqlType(0);

		CS_BTEL.setColumnName("CS_BTEL");
		CS_BTEL.setDataType(Variant.STRING);
		CS_BTEL.setPreferredOrdinal(11);
		CS_BTEL.setServerColumnName("CS_BTEL");
		CS_BTEL.setSqlType(0);

		CS_BCELL.setColumnName("CS_BCELL");
		CS_BCELL.setDataType(Variant.STRING);
		CS_BCELL.setPreferredOrdinal(12);
		CS_BCELL.setServerColumnName("CS_BCELL");
		CS_BCELL.setSqlType(0);

		CS_BFAX.setColumnName("CS_BFAX");
		CS_BFAX.setDataType(Variant.STRING);
		CS_BFAX.setPreferredOrdinal(13);
		CS_BFAX.setServerColumnName("CS_BFAX");
		CS_BFAX.setSqlType(0);

		CS_BEMAIL.setColumnName("CS_BEMAIL");
		CS_BEMAIL.setDataType(Variant.STRING);
		CS_BEMAIL.setPreferredOrdinal(14);
		CS_BEMAIL.setServerColumnName("CS_BEMAIL");
		CS_BEMAIL.setSqlType(0);

		CS_BCOMPANY.setColumnName("CS_BCOMPANY");
		CS_BCOMPANY.setDataType(Variant.STRING);
		CS_BCOMPANY.setPreferredOrdinal(15);
		CS_BCOMPANY.setServerColumnName("CS_BCOMPANY");
		CS_BCOMPANY.setSqlType(0);

		CS_BPOSITION.setColumnName("CS_BPOSITION");
		CS_BPOSITION.setDataType(Variant.STRING);
		CS_BPOSITION.setPreferredOrdinal(16);
		CS_BPOSITION.setServerColumnName("CS_BPOSITION");
		CS_BPOSITION.setSqlType(0);

		CS_BOADDR.setColumnName("CS_BOADDR");
		CS_BOADDR.setDataType(Variant.STRING);
		CS_BOADDR.setPreferredOrdinal(17);
		CS_BOADDR.setServerColumnName("CS_BOADDR");
		CS_BOADDR.setSqlType(0);

		CS_BOTEL.setColumnName("CS_BOTEL");
		CS_BOTEL.setDataType(Variant.STRING);
		CS_BOTEL.setPreferredOrdinal(18);
		CS_BOTEL.setServerColumnName("CS_BOTEL");
		CS_BOTEL.setSqlType(0);

		CS_BOCELL.setColumnName("CS_BOCELL");
		CS_BOCELL.setDataType(Variant.STRING);
		CS_BOCELL.setPreferredOrdinal(19);
		CS_BOCELL.setServerColumnName("CS_BOCELL");
		CS_BOCELL.setSqlType(0);

		CS_BOFAX.setColumnName("CS_BOFAX");
		CS_BOFAX.setDataType(Variant.STRING);
		CS_BOFAX.setPreferredOrdinal(20);
		CS_BOFAX.setServerColumnName("CS_BOFAX");
		CS_BOFAX.setSqlType(0);

		CS_BOEMAIL.setColumnName("CS_BOEMAIL");
		CS_BOEMAIL.setDataType(Variant.STRING);
		CS_BOEMAIL.setPreferredOrdinal(21);
		CS_BOEMAIL.setServerColumnName("CS_BOEMAIL");
		CS_BOEMAIL.setSqlType(0);

		CS_BBANKS.setColumnName("CS_BBANKS");
		CS_BBANKS.setDataType(Variant.STRING);
		CS_BBANKS.setPreferredOrdinal(22);
		CS_BBANKS.setServerColumnName("CS_BBANKS");
		CS_BBANKS.setSqlType(0);

		CS_BCARDS.setColumnName("CS_BCARDS");
		CS_BCARDS.setDataType(Variant.STRING);
		CS_BCARDS.setPreferredOrdinal(23);
		CS_BCARDS.setServerColumnName("CS_BCARDS");
		CS_BCARDS.setSqlType(0);

		CS_STITLE.setColumnName("CS_STITLE");
		CS_STITLE.setDataType(Variant.STRING);
		CS_STITLE.setPreferredOrdinal(24);
		CS_STITLE.setServerColumnName("CS_STITLE");
		CS_STITLE.setSqlType(0);

		CS_SLNAME.setColumnName("CS_SLNAME");
		CS_SLNAME.setDataType(Variant.STRING);
		CS_SLNAME.setPreferredOrdinal(25);
		CS_SLNAME.setServerColumnName("CS_SLNAME");
		CS_SLNAME.setSqlType(0);

		CS_SFNAME.setColumnName("CS_SFNAME");
		CS_SFNAME.setDataType(Variant.STRING);
		CS_SFNAME.setPreferredOrdinal(26);
		CS_SFNAME.setServerColumnName("CS_SFNAME");
		CS_SFNAME.setSqlType(0);

		CS_SMNAME.setColumnName("CS_SMNAME");
		CS_SMNAME.setDataType(Variant.STRING);
		CS_SMNAME.setPreferredOrdinal(27);
		CS_SMNAME.setServerColumnName("CS_SMNAME");
		CS_SMNAME.setSqlType(0);

		CS_SBIRTH.setColumnName("CS_SBIRTH");
		CS_SBIRTH.setDataType(Variant.TIMESTAMP);
		CS_SBIRTH.setDisplayMask("MM/dd/yyyy");
		CS_SBIRTH.setEditMask("MM/dd/yyyy");
		CS_SBIRTH.setPreferredOrdinal(28);
		CS_SBIRTH.setServerColumnName("CS_SBIRTH");
		CS_SBIRTH.setSqlType(0);

		CS_SNATION.setColumnName("CS_SNATION");
		CS_SNATION.setDataType(Variant.STRING);
		CS_SNATION.setPreferredOrdinal(29);
		CS_SNATION.setServerColumnName("CS_SNATION");
		CS_SNATION.setSqlType(0);

		CS_SCOMPANY.setColumnName("CS_SCOMPANY");
		CS_SCOMPANY.setDataType(Variant.STRING);
		CS_SCOMPANY.setPreferredOrdinal(30);
		CS_SCOMPANY.setServerColumnName("CS_SCOMPANY");
		CS_SCOMPANY.setSqlType(0);

		CS_SPOSITION.setColumnName("CS_SPOSITION");
		CS_SPOSITION.setDataType(Variant.STRING);
		CS_SPOSITION.setPreferredOrdinal(31);
		CS_SPOSITION.setServerColumnName("CS_SPOSITION");
		CS_SPOSITION.setSqlType(0);

		CS_SOADDR.setColumnName("CS_SOADDR");
		CS_SOADDR.setDataType(Variant.STRING);
		CS_SOADDR.setPreferredOrdinal(32);
		CS_SOADDR.setServerColumnName("CS_SOADDR");
		CS_SOADDR.setSqlType(0);

		CS_SOTEL.setColumnName("CS_SOTEL");
		CS_SOTEL.setDataType(Variant.STRING);
		CS_SOTEL.setPreferredOrdinal(33);
		CS_SOTEL.setServerColumnName("CS_SOTEL");
		CS_SOTEL.setSqlType(0);

		CS_SOCELL.setColumnName("CS_SOCELL");
		CS_SOCELL.setDataType(Variant.STRING);
		CS_SOCELL.setPreferredOrdinal(34);
		CS_SOCELL.setServerColumnName("CS_SOCELL");
		CS_SOCELL.setSqlType(0);

		CS_SOFAX.setColumnName("CS_SOFAX");
		CS_SOFAX.setDataType(Variant.STRING);
		CS_SOFAX.setPreferredOrdinal(35);
		CS_SOFAX.setServerColumnName("CS_SOFAX");
		CS_SOFAX.setSqlType(0);

		CS_SOEMAIL.setColumnName("CS_SOEMAIL");
		CS_SOEMAIL.setDataType(Variant.STRING);
		CS_SOEMAIL.setPreferredOrdinal(36);
		CS_SOEMAIL.setServerColumnName("CS_SOEMAIL");
		CS_SOEMAIL.setSqlType(0);

		CS_BSIG.setColumnName("CS_BSIG");
		CS_BSIG.setDataType(Variant.STRING);
		CS_BSIG.setPreferredOrdinal(37);
		CS_BSIG.setServerColumnName("CS_BSIG");
		CS_BSIG.setSqlType(0);

		CS_BPHOTO.setColumnName("CS_BPHOTO");
		CS_BPHOTO.setDataType(Variant.STRING);
		CS_BPHOTO.setPreferredOrdinal(38);
		CS_BPHOTO.setServerColumnName("CS_BPHOTO");
		CS_BPHOTO.setSqlType(0);

		CS_BSIGNED.setColumnName("CS_BSIGNED");
		CS_BSIGNED.setDataType(Variant.TIMESTAMP);
		CS_BSIGNED.setDisplayMask("MM/dd/yyyy");
		CS_BSIGNED.setEditMask("MM/dd/yyyy");
		CS_BSIGNED.setPreferredOrdinal(39);
		CS_BSIGNED.setServerColumnName("CS_BSIGNED");
		CS_BSIGNED.setSqlType(0);

		CS_SSIG.setColumnName("CS_SSIG");
		CS_SSIG.setDataType(Variant.STRING);
		CS_SSIG.setPreferredOrdinal(40);
		CS_SSIG.setServerColumnName("CS_SSIG");
		CS_SSIG.setSqlType(0);

		CS_SPHOTO.setColumnName("CS_SPHOTO");
		CS_SPHOTO.setDataType(Variant.STRING);
		CS_SPHOTO.setPreferredOrdinal(41);
		CS_SPHOTO.setServerColumnName("CS_SPHOTO");
		CS_SPHOTO.setSqlType(0);

		CS_SSIGNED.setColumnName("CS_SSIGNED");
		CS_SSIGNED.setDataType(Variant.TIMESTAMP);
		CS_SSIGNED.setDisplayMask("MM/dd/yyyy");
		CS_SSIGNED.setEditMask("MM/dd/yyyy");
		CS_SSIGNED.setPreferredOrdinal(42);
		CS_SSIGNED.setServerColumnName("CS_SSIGNED");
		CS_SSIGNED.setSqlType(0);

		CS_COMMENT.setColumnName("CS_COMMENT");
		CS_COMMENT.setDataType(Variant.STRING);
		CS_COMMENT.setPreferredOrdinal(43);
		CS_COMMENT.setServerColumnName("CS_COMMENT");
		CS_COMMENT.setSqlType(0);

// Calculated
		CS_NAME.setColumnName("CS_BTITLE");
		CS_NAME.setDataType(Variant.STRING);
		CS_NAME.setPreferredOrdinal(44);
		CS_NAME.setServerColumnName("CS_BTITLE");
		CS_NAME.setSqlType(0);
	}
}
