Dialect "secure"

;*************************************************************************
;*                                                                       *
;*                   Alpha Graphical User Interface                      *
;*                                                                       *
;*                              AlphaGUI                                 *
;*                                                                       *
;*                          Include file  v1.0                           *
;*                                                                       *
;*************************************************************************
;*                                                                       *
;*          Include this file to gain access to the functions            *
;*                                                                       *
;*************************************************************************
;*                                                                       *
;*                             Created by                                *
;*                                                                       *
;*                           Jeppe Nielsen                               *
;*                                                                       *
;*                               2003                                    *
;*                                                                       *
;*************************************************************************
;*                                                                       *
;*                              Website:                                 *
;*                                                                       *
;*                     www.dahlsgaards.dk/alphagui                       *
;*                                                                       *
;*                                                                       *
;*                              e-mail:                                  *
;*                                                                       *
;*                      nielsen_jeppe@hotmail.com                        *
;*                                                                       *
;*************************************************************************

;*************************************************************************
;* This version has been modified by yellowberry to update the behavior  *
;* of the library to work with Tricycle Racers and fix some bugs.        *
;*                                                                       *
;* Thank you Jeppe!                                                      *
;*************************************************************************

Const alphafps#=0.2 ;0.05 ;50/1000

Global alphacamera,alphacamerapivot

Global alphamousex,alphamousey,alphamousedown,alphamouseup,alphamouseclick,alphamousedeactivate

Global alphamousewheel,alphamousewheelremember

Global alphamousepointer,alphamousepointertexture,alphamousepointerhide=0

Global alphatimer,alphadelta#

Global alphagadgettimer

Global alphaorder


;*****************************************************************************************************
;*                                                                                                   *
;*                                              AlphaINIT                                            *
;*                                                                                                   *
;*****************************************************************************************************


Function alphainit(posx=0,posy=0,posz=0,x=0,y=0,wid=0,hei=0)
If wid=0 Then wid=GraphicsWidth()
If hei=0 Then hei=GraphicsHeight()

If alphacamerapivot<>0 Then FreeEntity alphacamerapivot : alphacamerapivot=0
If alphacamera<>0 Then FreeEntity alphacamera : alphacamera=0

alphacamera=CreateCamera()

CameraRange alphacamera,1.0,2.0
CameraClsMode alphacamera,0,0
CameraViewport alphacamera,x,y,wid,hei
EntityOrder alphacamera,-1

PositionEntity alphacamera,posx,posy,posz

alphacamerapivot=CreatePivot(alphacamera)

PositionEntity alphacamerapivot,-1,Float(GraphicsHeight())/GraphicsWidth(),1,0
scale#=2.0/GraphicsWidth()
ScaleEntity alphacamerapivot,scale,-scale,1


End Function

Function alphatofront()

HideEntity alphacamera
ShowEntity alphacamera

For f.alphafont=Each alphafont
	For n=0 To 255
		If f\char[n]<>0 Then HideEntity f\char[n]
	Next
Next

End Function

Function alphaclear()

alphaguidelete()
alphapointerdelete()
If alphacamerapivot<>0 Then FreeEntity alphacamerapivot : alphacamerapivot=0
If alphacamera<>0 Then FreeEntity alphacamera : alphacamera=0

End Function


;*****************************************************************************************************
;*                                                                                                   *
;*                                              AlphaGUI                                             *
;*                                                                                                   *
;*****************************************************************************************************

Type alphagui

Field camera,pivot
Field x,y,wid,hei

Field menuactive.alphamenu
Field menuin.alphamenu,menuout.alphamenu

Field gadgettouch.alphagadget
Field gadgetactive.alphagadget

Field gadgettouchclick.alphagadget

Field gadgetreleased.alphagadget

End Type

Function alphagetfilename$(filename$, file$)
If (filetype(file) = 1) Then
    Return file
Else
    Return (alphagetdir(filename) + alphaloadonlygetfile(file))
EndIf
Return ""
End Function

Function alphagetdir$(filename$)
    Local local0%
    Local local1$
    local0 = len(filename$)
    While (local0 >= 1)
        local1 = mid(filename$, local0, 1)
        If (local1 = "\") Then
            Return left(filename$, local0)
        EndIf
        local0 = local0 - 1
    Wend
    Return ""
End Function


Function alphaguiload(filename$,x=0,y=0,wid=0,hei=0)

If FileType(filename$)<>1 Then Return 0

If alphacamerapivot=0 Then Return 0

alphatempdir$=CurrentDir$()

ChangeDir alphaloadonlygetfile(filename$)

If wid=0 Then wid=GraphicsWidth()
If hei=0 Then hei=GraphicsHeight()

gui.alphagui=New alphagui

gui\x=x
gui\y=y
gui\wid=wid
gui\hei=hei

file=ReadFile(filename$)

;***************************
num=ReadLine(file)

If num=0 Then CloseFile file : Return 0

For n=1 To num

	m.alphamenu=New alphamenu
	m\gui=gui

	m\id$=ReadLine(file)
	m\x=ReadLine(file)
	m\y=ReadLine(file)

Next

;***************************

;***************************
num=ReadLine(file)

For n=1 To num

	l.alphalayer=New alphalayer
	l\gui=gui
	
	l\id$=ReadLine(file)
	l\hide=ReadLine(file)

Next
;***************************

;***************************
num=ReadLine(file)

For n=1 To num

	g.alphagadget=New alphagadget
	g\gui=gui

	g\id$=ReadLine(file)
	g\typ=ReadLine(file)
	
	g\x=gui\x+Float(ReadLine(file))*gui\wid
	g\y=gui\y+Float(ReadLine(file))*gui\hei
	g\wid=Float(ReadLine(file))*gui\wid
	g\hei=Float(ReadLine(file))*gui\hei

	g\tx=gui\x+Float(ReadLine(file))*gui\wid
	g\ty=gui\y+Float(ReadLine(file))*gui\hei
	g\twid=Float(ReadLine(file))*gui\wid
	g\thei=Float(ReadLine(file))*gui\hei


	g\txt$=ReadLine(file)
	g\txtpos=ReadLine(file)
	
	g\hide=ReadLine(file)
	
	For nn=0 To 4
	
		g\value$[nn]=ReadLine(file)
		g\val[nn]=ReadLine(file)
	
	Next
	
	g\xview=ReadLine(file)
	g\yview=ReadLine(file)
	
Next
;***************************

;***************************
num=ReadLine(file)

For n=1 To num

	f.alphafont=New alphafont
	f\gui=gui
	f\texturefile$=alphagetfilename(filename, ReadLine(file))
	f\textureflags=ReadLine(file)
	f\wid=ReadLine(file)
	f\hei=ReadLine(file)
	f\asciilow=ReadLine(file)
	f\asciihigh=ReadLine(file)
	f\kernx=Float(ReadLine(file))*gui\wid
	f\kerny=Float(ReadLine(file))*gui\hei
	
	f\meshwid#=Float(ReadLine(file))*gui\wid
	f\meshhei#=Float(ReadLine(file))*gui\hei
	
	f\name$=ReadLine(file)

Next
;***************************

;***************************
num=ReadLine(file)

For n=1 To num

	t.alphatemplate=New alphatemplate
	t\gui=gui
	t\original=ReadLine(file)
	t\r=ReadLine(file)
	t\g=ReadLine(file)
	t\b=ReadLine(file)
	t\texturefile$=alphagetfilename(filename, ReadLine(file))
	t\textureflags=ReadLine(file)
	t\alpha#=ReadLine(file)
	t\blendmode=ReadLine(file)
	t\scalex#=ReadLine(file)
	t\scaley#=ReadLine(file)
	t\fr=ReadLine(file)
	t\fg=ReadLine(file)
	t\fb=ReadLine(file)
	t\falpha#=ReadLine(file)
	t\fblendmode=ReadLine(file)
	t\fscalex#=ReadLine(file)
	t\fscaley#=ReadLine(file)
	t\fkernx=Float(ReadLine(file))*gui\wid
	t\fkerny=Float(ReadLine(file))*gui\hei
	t\name$=ReadLine(file)
	
Next

;***************************

;***************************

For l.alphalayer=Each alphalayer
	If l\gui=gui
		
		l\menu=Null
		num=ReadLine(file)
		n=0
		For am.alphamenu=Each alphamenu
			If am\gui=gui
				
				n=n+1
				If n=num Then l\menu=am : Exit
				
			EndIf
		Next
		
	EndIf
Next
;***************************


;assign links
;***************************
For g.alphagadget=Each alphagadget
	If g\gui=gui

		;g\layer=alphaloadalphalayer(ReadLine(file),gui) ;.alphalayer
		g\layer=Null
		num=ReadLine(file)
		n=0
		For al.alphalayer=Each alphalayer
			If al\menu\gui=gui
			
				n=n+1
				If n=num Then g\layer=al
				
			EndIf
		Next		
				
		;g\link=alphaloadalphamenu(ReadLine(file),gui) ;.alphamenu
		g\link=Null
		num=ReadLine(file)
		n=0
		For am.alphamenu=Each alphamenu
			If am\gui=gui
				
				n=n+1
				If n=num Then g\link=am : Exit
				
			EndIf
		Next
		
		

		For nn=0 To 2
			;g\template[n]=alphaloadalphatemplate(ReadLine(file),gui) ;template.alphatemplate[2]
			g\template[nn]=Null
			num=ReadLine(file)
			n=0
			For at.alphatemplate=Each alphatemplate
				If at\gui=gui
					
					n=n+1
					If n=num Then g\template[nn]=at
					
				EndIf
			Next
						
		Next
		
		;g\ptemplate[0]=alphaloadalphatemplate(ReadLine(file),gui) ;ptemplate.alphatemplate[1]
		;g\ptemplate[1]=alphaloadalphatemplate(ReadLine(file),gui) ;ptemplate.alphatemplate[1]
	
		For nn=0 To 2
		
			g\ptemplate[nn]=Null
			num=ReadLine(file)
			n=0
			For at.alphatemplate=Each alphatemplate
				If at\gui=gui
					
					n=n+1
					If n=num Then g\ptemplate[nn]=at
					
				EndIf
			Next
					
		Next
	
	

	EndIf
Next
;***************************

;***************************
For t.alphatemplate=Each alphatemplate
	If t\gui=gui
		;t\font=alphaloadalphafont(ReadLine(file),gui)
		t\font=Null
		num=ReadLine(file)
		n=0
		For af.alphafont=Each alphafont
			If af\gui=gui
		
				n=n+1
				If n=num Then t\font=af
			
			EndIf
		Next
		
		
	EndIf
Next
;***************************

mergegfx=ReadLine(file)

If mergegfx=1

	alphaloadextractfiles(filename$,".alphaguitemp")


EndIf

CloseFile file

;ClearTextureFilters

For f.alphafont=Each alphafont
If f\gui=gui
		
	frames=(f\asciihigh-f\asciilow)
	
	If mergegfx=0
	
		tex=LoadAnimTexture(f\texturefile$,f\textureflags,f\wid,f\hei,0,frames+1)
	
	Else
	
		tex=LoadAnimTexture(alphaloadonlygetfile$(f\texturefile$)+".alphaguitemp",f\textureflags,f\wid,f\hei,0,frames+1)
	
	EndIf
	
	For nn=0 To frames
	
	n=f\asciilow+nn
	
	;f\char[n]=CreateMesh(alphacamerapivot)
	f\char[n]=alphacreatesprite(alphacamerapivot)
		
	b=CreateBrush()
	BrushFX b,1
	If tex<>0 Then BrushTexture b,tex,nn
	
	PaintSurface GetSurface(f\char[n],1),b
	;s=CreateSurface(f\char[n],b)
	;v1=AddVertex(s,0,0,0,0,0)
	;v2=AddVertex(s,0,2,0,0,2)
	;v3=AddVertex(s,2,0,0,2,0)
	;AddTriangle(s,v1,v2,v3)
	;FlipMesh f\char[n]
	ScaleMesh f\char[n],f\meshwid,f\meshhei,1
	FreeBrush b
	HideEntity f\char[n]
	Next
	
	If tex<>0 Then FreeTexture tex
	
EndIf
Next


For t.alphatemplate=Each alphatemplate
	If t\gui=gui
	
		If t\texturefile$<>"" 
		
			If mergegfx=0
			
				t\texture=LoadTexture(t\texturefile$,t\textureflags)
			
			Else
			
				t\texture=LoadTexture(alphaloadonlygetfile$(t\texturefile$)+".alphaguitemp",t\textureflags)
						
			EndIf
			
		Else
			
			t\texture=0
			
		EndIf
		
		
		If t\texture<>0 Then ScaleTexture t\texture,t\scalex#,t\scaley#
	
	EndIf
Next

If mergegfx=1

For ag.alphagfxfile=Each alphagfxfile
DeleteFile ag\name$
Next

Delete Each alphagfxfile

EndIf


For a.alphagadget=Each alphagadget
	If a\gui=gui
		
		alphagadgetaddto(a)
		
	EndIf
Next

For m.alphamenu=Each alphamenu
If m\gui=gui

gui\menuout=gui\menuactive
gui\menuactive=m
gui\menuin=m
Exit

EndIf

Next

ChangeDir alphatempdir$

Return Handle(gui)

End Function

Function alphaguidelete(guibank=0)

For g.alphagui=Each alphagui

If g=Object.alphagui(guibank) Or guibank=0

For m.alphamenu=Each alphamenu

	If m\gui=g
		
		For l.alphalayer=Each alphalayer
		
			If l\menu=m
			
				For a.alphagadget=Each alphagadget
				
					If a\layer=l
					
						If a\e[0]<>0 Then FreeEntity a\e[0]:a\e[0]=0
						If a\e[1]<>0 Then FreeEntity a\e[1]:a\e[1]=0
						If a\e[2]<>0 Then FreeEntity a\e[2]:a\e[2]=0
						
						If a\ent[0]<>0 Then FreeEntity a\ent[0]:a\ent[0]=0
						If a\ent[1]<>0 Then FreeEntity a\ent[1]:a\ent[1]=0
						If a\ent[2]<>0 Then FreeEntity a\ent[2]:a\ent[2]=0
						If a\ent[3]<>0 Then FreeEntity a\ent[3]:a\ent[3]=0
						
						If a\f<>0 Then FreeEntity a\f
						
						For n=0 To 2
						
						If a\template[n]<>Null
							
							If a\template[n]\texture<>0 Then FreeTexture a\template[n]\texture
							If a\template[n]\editorimage<>0 Then FreeImage a\template[n]\editorimage
							If a\template[n]\editorfontimage<>0 Then FreeImage a\template[n]\editorfontimage
						
							Delete a\template[n]
						
						EndIf
						
						Next
						
						For n=0 To 2
						
						If a\ptemplate[n]<>Null
							
							If a\ptemplate[n]\texture<>0 Then FreeTexture a\ptemplate[n]\texture
							If a\ptemplate[n]\editorimage<>0 Then FreeImage a\ptemplate[n]\editorimage
							If a\ptemplate[n]\editorfontimage<>0 Then FreeImage a\ptemplate[n]\editorfontimage
						
							Delete a\ptemplate[n]
						
						EndIf
						
						Next
						
						Delete a
												
					EndIf
				
				Next
				
				Delete l
				
			EndIf
		
		Next
		
		Delete m
	
	EndIf

Next

For t.alphatemplate=Each alphatemplate
	If t\gui=g

		If t\texture<>0 Then FreeTexture t\texture

		Delete t

	EndIf
Next

For f.alphafont=Each alphafont
	If f\gui=g

		For n=0 To 255
	
			If f\char[n]<>0 Then FreeEntity f\char[n]
	
		Next
		
		If f\editorimage<>0 Then FreeImage f\editorimage
		
		Delete f

	EndIf
Next

Delete g

EndIf
Next

End Function


;0 = nothing going on
;1 = a gadget is touched and no gadget is active
;2 = a gadget is touched and a gadget is active
;3 = a gadget is not touched and a gadget is active

Function alphaguistate(guibank=0)
If guibank=0
g.alphagui=First alphagui
Else
g.alphagui=Object.alphagui(guibank)
EndIf
If g=Null Then Return
If g\gadgettouch<>Null And g\gadgetactive=Null Then Return 1
If g\gadgettouch<>Null And g\gadgetactive<>Null Then Return 2
If g\gadgettouch=Null And g\gadgetactive<>Null Then Return 3

Return 0
End Function

Type alphagfxfile

Field name$

End Type

Function alphaloadextractfiles(filename$,extention$)

Delete Each alphagfxfile

If FileType(filename$)<>1 Then Return

file=ReadFile(filename$)

If file=0 Then Return

While Eof(file)=False

lin$=ReadLine(file)

If lin$="alphanewimage_!#?%&/()="

	fname$=ReadLine(file)
	size=ReadLine(file)

	f=WriteFile(fname$+extention$)
	
	For n=1 To size

	WriteByte f,ReadByte(file)

	Next
	
	CloseFile f

	a.alphagfxfile=New alphagfxfile
	a\name$=fname$+extention$

EndIf

Wend

CloseFile file

End Function

Function alphaloadonlygetfile$(path$) 
For a = Len(path$) To 1 Step -1 
byte$ = Mid(path$,a,1) 
If byte$="\" 
Return Right(path$,Len(path$)-a) 
EndIf 
Next 
Return path$ 
End Function

Function alphapointer(file$,flags=1+2,scalex#=1,scaley#=1)

;ClearTextureFilters

If alphamousepointer<>0 Then FreeEntity alphamousepointer
If alphamousepointertexture<>0 Then FreeTexture alphamousepointertexture

i=LoadImage(file$)

If i=0 Then Return

wid=ImageWidth(i)
hei=ImageHeight(i)
FreeImage i

alphamousepointer=CreateMesh(alphacamerapivot)
s=CreateSurface(alphamousepointer)
v0=AddVertex(s,0,0,0,0,0)
v1=AddVertex(s,1,0,0,1,0)
v2=AddVertex(s,0,1,0,0,1)
v3=AddVertex(s,1,1,0,1,1)
AddTriangle s,v0,v1,v2 
AddTriangle s,v1,v3,v2
EntityFX alphamousepointer,13



ScaleMesh alphamousepointer,Float(wid)*scalex,Float(hei)*scaley,1

alphamousepointertexture=LoadTexture(file$,flags)

EntityTexture alphamousepointer,alphamousepointertexture


alphagadgetupdateorder(-2)

alphamousepointerhide=0

End Function

Function alphapointershow()
alphamousepointerhide=0
If alphamousepointer<>0 Then ShowEntity alphamousepointer
End Function

Function alphapointerhide()
alphamousepointerhide=1
If alphamousepointer<>0 Then HideEntity alphamousepointer
End Function

Function alphapointerdelete()

If alphamousepointer<>0 Then FreeEntity alphamousepointer:alphamousepointer=0
If alphamousepointertexture<>0 Then FreeTexture alphamousepointertexture:alphamousepointertexture=0

End Function

;*****************************************************************************************************
;*                                                                                                   *
;*                                              AlphaFONT                                            *
;*                                                                                                   *
;*****************************************************************************************************


Type alphafont

Field gui.alphagui
Field texturefile$,textureflags
Field wid,hei
Field char[256]
Field asciilow,asciihigh
Field kernx,kerny

Field meshwid#
Field meshhei#

Field name$

Field editorimage

End Type

Function alphafonttext(a.alphagadget,xs,ys,txt$,f.alphafont,xcen=0,ycen=0,xscale#=1,yscale#=1,kernx=0,kerny=0)
If kernx=0 Then kernx=f\kernx
If kerny=0 Then kerny=f\kerny

;kernx=kernx*xscale

xresi#=1/xscale#
yresi#=1/yscale#

dx=-(f\meshwid-kernx)/2
dy=-(f\meshhei-kerny)/2

m=CreateMesh(alphacamerapivot)


l=Len(txt$)

x=x+dx
y=y+dy

If xcen=1

x=x-(l*kernx)/2

EndIf

If ycen=1

y=y-kerny/2

EndIf



For n=1 To l
char=Asc(Mid$(txt$,n,1))
me=f\char[char]

If me<>0
If char<>32
PositionMesh me,xs*xresi+x,ys*yresi+y,0
ScaleMesh me,xscale,yscale,1
AddMesh me,m
ScaleMesh me,xresi,yresi,1
PositionMesh me,-(xs*xresi+x),-(ys*yresi+y),0
EndIf
EndIf

x=x+kernx

Next

PositionMesh m,-a\x,-a\y,0

PositionEntity m,a\x,a\y,0

Return m

End Function


Function alphafonttextclip(a.alphagadget,cx,cy,cwid,chei,xs,ys,txt$,f.alphafont,xcen=0,ycen=0,xscale#=1,yscale#=1,kernx=0,kerny=0)
If kernx=0 Then kernx=f\kernx
If kerny=0 Then kerny=f\kerny


xresi#=1/xscale#
yresi#=1/yscale#

dx=-(f\meshwid-kernx)/2
dy=-(f\meshhei-kerny)/2

m=CreateMesh(alphacamerapivot)

l=Len(txt$)

x=x+dx
y=y+dy

If xcen=1

x=x-(l*kernx)/2

EndIf

If ycen=1

y=y-kerny/2

EndIf

For n=1 To l

xp=xs*xresi+x
yp=ys*yresi+y

cxp=(xp-dx)*xscale
cyp=(yp-dy)*yscale

If cxp>=cx
If cyp>=cy
If cxp+kernx*xscale<=cx+cwid
If cyp+kerny*yscale<=cy+chei

char=Asc(Mid$(txt$,n,1))
me=f\char[char]

If char<>32
If me<>0
PositionMesh me,xp,yp,0
ScaleMesh me,xscale,yscale,1
AddMesh me,m
ScaleMesh me,xresi,yresi,1
PositionMesh me,-xp,-yp,0
EndIf
EndIf

EndIf
EndIf
EndIf
EndIf

x=x+kernx

Next

PositionMesh m,-a\x,-a\y,0

PositionEntity m,a\x,a\y,0

Return m

End Function


Function alphafonttextlines(a.alphagadget,xss,yss,txtt$,f.alphafont,xcen=0,ycen=0,xscale#=1,yscale#=1,kernx=0,kerny=0)
If kernx=0 Then kernx=f\kernx
If kerny=0 Then kerny=f\kerny

;kernx=kernx*xscale

xresi#=1/xscale#
yresi#=1/yscale#

dx=-(f\meshwid-kernx)/2
dy=-(f\meshhei-kerny)/2

m=CreateMesh(alphacamerapivot)

y=y+dy
ys=yss


If ycen=1

y=y-kerny/2

EndIf


bn=0:nm=0
Repeat
hen2=Instr(txtt$,"|",nm+1)
hen=hen2-nm
txt$=Mid$(txtt$,nm+1,hen-1)

l=Len(txt$)

xs=xss
x=dx

If xcen=1

x=x-(l*kernx)/2

EndIf




For n=1 To l
char=Asc(Mid$(txt$,n,1))
me=f\char[char]

If me<>0
If char<>32
PositionMesh me,xs*xresi+x,ys*yresi+y,0
ScaleMesh me,xscale,yscale,1
AddMesh me,m
ScaleMesh me,xresi,yresi,1
PositionMesh me,-(xs*xresi+x),-(ys*yresi+y),0
EndIf
EndIf

x=x+kernx

Next



nm=nm+hen
bn=bn+1
y=y+kerny
Until hen2=0

PositionMesh m,-a\x,-a\y,0

PositionEntity m,a\x,a\y,0

Return m

End Function

Function alphafonttextlinesclip(a.alphagadget,cx,cy,cwid,chei,xss,yss,txtt$,f.alphafont,xcen=0,ycen=0,xscale#=1,yscale#=1,kernx=0,kerny=0)
If kernx=0 Then kernx=f\kernx
If kerny=0 Then kerny=f\kerny

;kernx=kernx*xscale

xresi#=1/xscale#
yresi#=1/yscale#

dx=-(f\meshwid-kernx)/2
dy=-(f\meshhei-kerny)/2

m=CreateMesh(alphacamerapivot)

y=y+dy
ys=yss


If ycen=1

y=y-kerny/2

EndIf


bn=0:nm=0
Repeat
hen2=Instr(txtt$,"|",nm+1)
hen=hen2-nm
txt$=Mid$(txtt$,nm+1,hen-1)

l=Len(txt$)

xs=xss
x=dx

If xcen=1

x=x-(l*kernx)/2

EndIf




For n=1 To l

xp=xs*xresi+x
yp=ys*yresi+y

cxp=(xp-dx)*xscale
cyp=(yp-dy)*yscale

If cxp>=cx
If cyp>=cy
If cxp+kernx*xscale<=cx+cwid
If cyp+kerny*yscale<=cy+chei

char=Asc(Mid$(txt$,n,1))
me=f\char[char]

If me<>0
If char<>32
PositionMesh me,xs*xresi+x,ys*yresi+y,0
ScaleMesh me,xscale,yscale,1
AddMesh me,m
ScaleMesh me,xresi,yresi,1
PositionMesh me,-(xs*xresi+x),-(ys*yresi+y),0
EndIf
EndIf


EndIf
EndIf
EndIf
EndIf

x=x+kernx

Next



nm=nm+hen
bn=bn+1
y=y+kerny
Until hen2=0

PositionMesh m,-a\x,-a\y,0

PositionEntity m,a\x,a\y,0

Return m

End Function





;*****************************************************************************************************
;*                                                                                                   *
;*                                              AlphaMENU                                            *
;*                                                                                                   *
;*****************************************************************************************************

Type alphamenu

Field gui.alphagui

Field id$

Field x,y
Field wid,hei

End Type

Function alphamenuset(id$)
For a.alphamenu=Each alphamenu
	If a\id$=id$
		If a\gui\menuactive<>a
		a\gui\menuout=a\gui\menuactive
		a\gui\menuactive=a
		a\gui\menuin=a
		EndIf
		Return
	EndIf
Next
End Function

Function alphamenuget$(guibank=0)
If guibank=0
g.alphagui=First alphagui
Else
g.alphagui=Object.alphagui(guibank)
EndIf
If g=Null Then Return
Return g\menuactive\id$
End Function

Function alphamenuin$(guibank=0)
If guibank=0
g.alphagui=First alphagui
Else
g.alphagui=Object.alphagui(guibank)
EndIf
If g=Null Then Return
m.alphamenu=g\menuin
If m=Null Then Return
g\menuin=Null
Return m\id$
End Function

Function alphamenuout$(guibank=0)
If guibank=0
g.alphagui=First alphagui
Else
g.alphagui=Object.alphagui(guibank)
EndIf
If g=Null Then Return
m.alphamenu=g\menuout
If m=Null Then Return
g\menuout=Null
Return m\id$
End Function

;*****************************************************************************************************
;*                                                                                                   *
;*                                              AlphaLAYER                                           *
;*                                                                                                   *
;*****************************************************************************************************


Type alphalayer

Field gui.alphagui

Field menu.alphamenu

Field id$

Field hide

End Type

Function alphalayershow(id$)
For a.alphalayer=Each alphalayer
	If a\id$=id$
		a\hide=0
		Return
	EndIf
Next
End Function

Function alphalayerhide(id$)
For a.alphalayer=Each alphalayer
	If a\id$=id$
		a\hide=1
		Return
	EndIf
Next
End Function

;*****************************************************************************************************
;*                                                                                                   *
;*                                              AlphaTEMPLATE                                        *
;*                                                                                                   *
;*****************************************************************************************************

Type alphatemplate

Field gui.alphagui

Field original ;=1 then created by user and not when created new gadget

Field r,g,b
Field texturefile$,texture,textureflags
Field alpha#,blendmode
Field scalex#,scaley#

Field font.alphafont
Field fr,fg,fb
Field falpha#,fblendmode
Field fscalex#,fscaley#
Field fkernx,fkerny

Field name$

Field editorimage,editorfontimage

End Type

;*****************************************************************************************************
;*                                                                                                   *
;*                                              AlphaGADGET                                          *
;*                                                                                                   *
;*****************************************************************************************************

;Type alphalink
;Field link.alphagadget
;End Type

Type alphagadget

Field gui.alphagui

Field layer.alphalayer

Field id$

Field typ

Field x,y,wid,hei

Field tx,ty,twid,thei

Field state,bstate,stateanimpos#

Field template.alphatemplate[2]

Field alpha#[2]

Field e[2]

;******

;parts ie. cursor, dropdown background etc
Field ptemplate.alphatemplate[2]

Field palpha#[2] ;part alpha

;******

Field falpha#	; Text alpha

Field f,fr,fg,fb ;Text handle and color
	
Field txt$,txtpos

Field fadein

Field hide

Field ent[3]

Field value$[4]

Field val[4]

Field xview,yview

Field link.alphamenu

Field gadgetlink.alphagadget

End Type

Function alphagettext$(txt$,n=0)
bn=0:nm=0
Repeat
hen2=Instr(txt$,"|",nm+1)
hen=hen2-nm
	If n=bn
		Return Mid$(txt$,nm+1,hen-1)
	EndIf
nm=nm+hen
bn=bn+1
Until hen2=0

End Function

Function alphacounttext(txt$)
bn=0:nm=0
Repeat
hen2=Instr(txt$,"|",nm+1)
hen=hen2-nm
nm=nm+hen
bn=bn+1
Until hen2=0

Return bn
End Function



Function alphacreatesprite(parent,wid#=1,hei#=1)
	e=CreateMesh(parent)
	s=CreateSurface(e)
	v0=AddVertex(s,0,0,0,0,0)
	v1=AddVertex(s,1,0,0,1,0)
	v2=AddVertex(s,0,1,0,0,1)
	v3=AddVertex(s,1,1,0,1,1)
	AddTriangle s,v0,v1,v2 
	AddTriangle s,v1,v3,v2
	EntityFX e,13
	ScaleMesh e,wid,hei,1
Return e
End Function

Function alphagadgetaddto(a.alphagadget)

;ClearTextureFilters

;add to
If a\e[0]<>0 Then FreeEntity a\e[0]:a\e[0]=0
If a\e[1]<>0 Then FreeEntity a\e[1]:a\e[1]=0
If a\e[2]<>0 Then FreeEntity a\e[2]:a\e[2]=0

If a\typ=0

	a\e[0]=alphacreatesprite(alphacamerapivot,a\twid,a\thei)

	If a\template[0]\texture<>0
		EntityTexture a\e[0],a\template[0]\texture
	EndIf

Else

	For n=0 To 2
	
		a\e[n]=alphacreatesprite(alphacamerapivot,a\twid,a\thei)
	
		If a\template[n]\texture<>0
			EntityTexture a\e[n],a\template[n]\texture
		EndIf
	
	Next

EndIf

If a\ent[0]<>0 Then FreeEntity a\ent[0]:a\ent[0]=0
If a\ent[1]<>0 Then FreeEntity a\ent[1]:a\ent[1]=0
If a\ent[2]<>0 Then FreeEntity a\ent[2]:a\ent[2]=0
If a\ent[3]<>0 Then FreeEntity a\ent[3]:a\ent[3]=0

Select a\typ

Case 2,3,4 ;text/integer/float boxes

a\ent[1]=alphacreatesprite(alphacamerapivot,a\template[0]\fscalex*a\template[0]\fkernx,a\template[0]\fscaley*a\template[0]\fkerny)
If a\ptemplate[0]\texture<>0
	EntityTexture a\ent[1],a\ptemplate[0]\texture
EndIf

EntityAlpha a\ent[1],a\palpha[0]
EntityColor a\ent[1],a\ptemplate[0]\r,a\ptemplate[0]\g,a\ptemplate[0]\b
EntityBlend a\ent[1],a\ptemplate[0]\blendmode

a\val[0]=Len(a\value[0])

Case 6; drop down

a\val[0]=alphacounttext(a\value$[1])
a\val[1]=a\val[0]*a\template[0]\fscaley*a\template[0]\fkerny

fy=a\template[0]\fscaley*a\template[0]\fkerny
a\val[2]=(a\hei/2-fy/2)+a\val[1]
a\val[3]=a\hei

a\ent[0]=alphacreatesprite(alphacamerapivot,a\wid,a\val[1])
If a\ptemplate[0]\texture<>0
	EntityTexture a\ent[0],a\ptemplate[0]\texture
EndIf

EntityAlpha a\ent[0],a\palpha[0]
EntityColor a\ent[0],a\ptemplate[0]\r,a\ptemplate[0]\g,a\ptemplate[0]\b
EntityBlend a\ent[0],a\ptemplate[0]\blendmode

a\ent[1]=alphacreatesprite(alphacamerapivot,a\wid,a\template[0]\fscaley*a\template[0]\fkerny)
If a\ptemplate[1]\texture<>0
	EntityTexture a\ent[1],a\ptemplate[1]\texture
EndIf

EntityAlpha a\ent[1],a\palpha[1]
EntityColor a\ent[1],a\ptemplate[1]\r,a\ptemplate[1]\g,a\ptemplate[1]\b
EntityBlend a\ent[1],a\ptemplate[1]\blendmode

Case 7 ;Toggle box

a\val[0]=alphacounttext(a\value$[1])-1

Case 8 ; horizontal slider

size=a\wid/2
If a\hei<a\wid Then size=a\hei

a\val[0]=size

a\ent[0]=alphacreatesprite(alphacamerapivot,size,size)
If a\ptemplate[0]\texture<>0
	EntityTexture a\ent[0],a\ptemplate[0]\texture
EndIf

EntityAlpha a\ent[0],a\palpha[0]
EntityColor a\ent[0],a\ptemplate[0]\r,a\ptemplate[0]\g,a\ptemplate[0]\b
EntityBlend a\ent[0],a\ptemplate[0]\blendmode

Case 9 ; horizontal slider

size=a\hei/2
If a\wid<a\hei Then size=a\wid

a\val[0]=size

a\ent[0]=alphacreatesprite(alphacamerapivot,size,size)
If a\ptemplate[0]\texture<>0
	EntityTexture a\ent[0],a\ptemplate[0]\texture
EndIf

EntityAlpha a\ent[0],a\palpha[0]
EntityColor a\ent[0],a\ptemplate[0]\r,a\ptemplate[0]\g,a\ptemplate[0]\b
EntityBlend a\ent[0],a\ptemplate[0]\blendmode

Case 10 ; h/v-slider

size=a\hei
If a\wid<a\hei Then size=a\wid
a\val[0]=size*0.33

a\ent[0]=alphacreatesprite(alphacamerapivot,a\val[0],a\val[0])
If a\ptemplate[0]\texture<>0
	EntityTexture a\ent[0],a\ptemplate[0]\texture
EndIf

EntityAlpha a\ent[0],a\palpha[0]
EntityColor a\ent[0],a\ptemplate[0]\r,a\ptemplate[0]\g,a\ptemplate[0]\b
EntityBlend a\ent[0],a\ptemplate[0]\blendmode

Case 11 ; checkbox

For n=0 To 1

a\ent[n]=alphacreatesprite(alphacamerapivot,a\wid,a\hei)
If a\ptemplate[n]\texture<>0
	EntityTexture a\ent[n],a\ptemplate[n]\texture
EndIf

EntityAlpha a\ent[n],a\palpha[n]
EntityColor a\ent[n],a\ptemplate[n]\r,a\ptemplate[n]\g,a\ptemplate[n]\b
EntityBlend a\ent[n],a\ptemplate[n]\blendmode

Next

Case 12 ; options list

a\val[0]=alphacounttext(a\value$[1])
a\val[1]=a\val[0]*a\template[0]\fscaley*a\template[0]\fkerny
a\val[3]=a\val[1]>a\hei ; if all items height is higher that gadget height then true

If a\val[3]=0
	a\yview=0
	a\ent[0]=alphacreatesprite(alphacamerapivot,a\wid,a\template[0]\fscaley*a\template[0]\fkerny)
Else
	a\ent[0]=alphacreatesprite(alphacamerapivot,Float(a\wid)*0.9,a\template[0]\fscaley*a\template[0]\fkerny)
EndIf

If a\ptemplate[0]\texture<>0
	EntityTexture a\ent[0],a\ptemplate[0]\texture
EndIf

EntityAlpha a\ent[0],a\palpha[0]
EntityColor a\ent[0],a\ptemplate[0]\r,a\ptemplate[0]\g,a\ptemplate[0]\b
EntityBlend a\ent[0],a\ptemplate[0]\blendmode

If a\val[3]=1
	
	a\ent[2]=alphacreatesprite(alphacamerapivot,Float(a\wid)*0.1,a\hei)
	If a\ptemplate[1]\texture<>0
		EntityTexture a\ent[2],a\ptemplate[1]\texture
	EndIf
	
	EntityAlpha a\ent[2],a\palpha[1]
	EntityColor a\ent[2],a\ptemplate[1]\r,a\ptemplate[1]\g,a\ptemplate[1]\b
	EntityBlend a\ent[2],a\ptemplate[1]\blendmode
	
	If (Float(a\wid)*0.1)<a\hei
		a\val[4]=Float(a\wid)*0.1
	Else
		a\val[4]=a\hei
	EndIf
	
	a\ent[3]=alphacreatesprite(alphacamerapivot,a\val[4],a\val[4])
	
	If a\ptemplate[2]\texture<>0
		EntityTexture a\ent[3],a\ptemplate[2]\texture
	EndIf
	
	EntityAlpha a\ent[3],a\palpha[2]
	EntityColor a\ent[3],a\ptemplate[2]\r,a\ptemplate[2]\g,a\ptemplate[2]\b
	EntityBlend a\ent[3],a\ptemplate[2]\blendmode

	For n=0 To 2
	ScaleMesh a\e[n],1/Float(a\wid),1,0
	ScaleMesh a\e[n],Float(a\wid)*0.9,1,0
	Next
	
Else

	a\ent[1]=0
	a\ent[2]=0

EndIf




End Select

alphagadgetupdate(a,0)
alphagadgetupdate(a,1)

alphagadgetmove(a,a\x,a\y)

End Function

Function alphagadgetupdateorder(order=-1)

For a.alphagadget=Each alphagadget

If a\e[0]<>0

If a\typ=0

EntityOrder a\e[0],order : order=order-1

Else

EntityOrder a\e[0],order : order=order-1
EntityOrder a\e[1],order : order=order-1
EntityOrder a\e[2],order : order=order-1

EndIf

If a\f<>0 Then EntityOrder a\f,order : order=order-1

Select a\typ

;Case 0,1

Case 2,3,4
EntityOrder a\ent[0],order : order=order-1
EntityOrder a\ent[1],order : order=order-1

Case 6
EntityOrder a\ent[0],order : order=order-1
EntityOrder a\ent[2],order : order=order-1
EntityOrder a\ent[1],order : order=order-1


Case 7
EntityOrder a\ent[0],order : order=order-1

Case 8,9,10
EntityOrder a\ent[0],order : order=order-1

Case 11
EntityOrder a\ent[0],order : order=order-1
EntityOrder a\ent[1],order : order=order-1

Case 12
EntityOrder a\ent[1],order : order=order-1
EntityOrder a\ent[0],order : order=order-1
If a\val[3]=1
EntityOrder a\ent[2],order : order=order-1
EntityOrder a\ent[3],order : order=order-1
EndIf

End Select

EndIf
Next

alphaorder = order
If alphamousepointer<>0
EntityOrder alphamousepointer,order-10
EndIf

End Function


Function alphagadgetmove(a.alphagadget,x,y)
a\x=x
a\y=y
a\tx=x
a\ty=y
If a\typ=0
	PositionEntity a\e[0],x,y,0
	
	If a\f<>0
	PositionEntity a\f,x,y,0
	EndIf
	
	Return 	

Else

	For n=0 To 2
	PositionEntity a\e[n],x,y,0
	Next

EndIf

If a\f<>0
PositionEntity a\f,x,y,0 ;(1/Float(x))*2,(1/Float(y))*10,0 ;text
EndIf

Select a\typ

Case 2,3,4
If a\ent[0]<>0 Then PositionEntity a\ent[0],x,y,0 ;text

xwid#=a\template[0]\fkernx*a\template[0]\fscalex
pos=a\val[0]*xwid-a\xview
PositionEntity a\ent[1],a\x+pos-a\wid/2,a\y+a\hei/2-(a\template[0]\fkerny*a\template[0]\fscaley)/2,0

Case 6
If a\ent[2]<>0 Then PositionEntity a\ent[2],x,y,0 ;text 

fy=a\template[0]\fscaley*a\template[0]\fkerny
yp=y+a\val[3]/2-fy/2

PositionEntity a\ent[0],x,yp,0
val=a\value[0]
PositionEntity a\ent[1],x,yp+val*fy,0

Case 7
If a\ent[0]<>0 Then PositionEntity a\ent[0],x,y,0 ;text

Case 8

va#=a\value[0]
PositionEntity a\ent[0],x+va#*(a\wid-a\val[0]),y+a\hei/2-a\val[0]/2,0 

Case 9

va#=a\value[0]
PositionEntity a\ent[0],x+a\wid/2-a\val[0]/2,y+va#*(a\hei-a\val[0]),0 

Case 10
va#=a\value[0]
va2#=a\value[1]
PositionEntity a\ent[0],x+va#*(a\wid-a\val[0]),y+va2#*(a\hei-a\val[0]),0

Case 11
PositionEntity a\ent[0],x,y,0
PositionEntity a\ent[1],x,y,0

Case 12
If a\ent[1]<>0 Then PositionEntity a\ent[1],x,y,0 ;text

If a\val[2]=0

fy=a\template[0]\fscaley*a\template[0]\fkerny
val=a\value[0]

yp=a\y+val*fy-a\yview

PositionEntity a\ent[0],x,yp,0

EndIf

If a\val[3]=1
	
	If a\ent[2]<>0 Then PositionEntity a\ent[2],x+Float(a\wid)*0.9,y,0
	
	yp=Float( (a\yview)/Float((a\val[1]-(a\hei))) )*Float((a\hei-1)-a\val[4])
	
	If a\ent[3]<>0 Then PositionEntity a\ent[3],x+Float(a\wid)*0.9,y+yp,0
	
EndIf




End Select



End Function

Function alphagadgetresize(a.alphagadget,wid,hei)
If wid<1 Then wid=1
If hei<1 Then hei=1

If a\typ=0

	ScaleMesh a\e[0],1/Float(a\wid),1/Float(a\hei),0
	ScaleMesh a\e[0],Float(wid),Float(hei),0
	
	a\wid=wid
	a\hei=hei
	a\twid=wid
	a\thei=hei
	
	alphagadgetupdate(a,1)

Else

	Select a\typ
	
	Case 6
		a\val[3]=hei
	
	End Select
	
	a\wid=wid
	a\hei=hei
	a\twid=wid
	a\thei=hei
	
	alphagadgetaddto(a)

EndIf

End Function

Function alphagadgetupdate(a.alphagadget,updatetext=1)

If updatetext=1


	If a\typ=0
	
	EntityColor a\e[0],a\template[0]\r,a\template[0]\g,a\template[0]\b
	EntityAlpha a\e[0],a\alpha#[0]
	EntityBlend a\e[0],a\template[0]\blendmode
	
	Else
	
	For n=0 To 2
		EntityColor a\e[n],a\template[n]\r,a\template[n]\g,a\template[n]\b
		EntityAlpha a\e[n],a\alpha#[n]
		EntityBlend a\e[n],a\template[n]\blendmode
	Next
	
	EndIf

	If a\f<>0 
		FreeEntity a\f
		a\f=0
	EndIf
	
	If a\txt$<>""
	
		Select a\txtpos
		
		Case 0
		a\f=alphafonttext(a,a\x+a\wid/2,a\y+a\hei/2,a\txt$,a\template[0]\font,1,1,a\template[0]\fscalex#,a\template[0]\fscaley#,a\template[0]\fkernx,a\template[0]\fkerny)
			
		Case 1
		wid=a\template[0]\fkernx*Len(a\txt$)*a\template[0]\fscalex#
		a\f=alphafonttext(a,a\x-wid,a\y+a\hei/2,a\txt$,a\template[0]\font,0,1,a\template[0]\fscalex#,a\template[0]\fscaley#,a\template[0]\fkernx,a\template[0]\fkerny)
		
		Case 2
		a\f=alphafonttext(a,a\x+a\wid/2,a\y-a\template[0]\fkerny*a\template[0]\fscaley#,a\txt$,a\template[0]\font,1,0,a\template[0]\fscalex#,a\template[0]\fscaley#,a\template[0]\fkernx,a\template[0]\fkerny)
		
		Case 3
		a\f=alphafonttext(a,a\x+a\wid,a\y+a\hei/2,a\txt$,a\template[0]\font,0,1,a\template[0]\fscalex#,a\template[0]\fscaley#,a\template[0]\fkernx,a\template[0]\fkerny)
		
		Case 4
		a\f=alphafonttext(a,a\x+a\wid/2,a\y+a\hei,a\txt$,a\template[0]\font,1,0,a\template[0]\fscalex#,a\template[0]\fscaley#,a\template[0]\fkernx,a\template[0]\fkerny)
			
			
		End Select
		
		EntityColor a\f,a\fr,a\fg,a\fb
		EntityAlpha a\f,a\falpha#
		EntityBlend a\f,a\template[a\state]\fblendmode
			
	EndIf

Else



Select a\typ

;Case 0 ;label

;Case 1 ;button

Case 2,3,4 ; Text/Integer/Float boxes

If a\ent[0]<>0 Then FreeEntity a\ent[0]
a\ent[0]=alphafonttextclip(a,a\x,a\y,a\wid,a\hei,a\x-a\xview,a\y+a\hei/2,a\value$[0],a\template[0]\font,0,1,a\template[0]\fscalex#,a\template[0]\fscaley#,a\template[0]\fkernx,a\template[0]\fkerny)

EntityColor a\ent[0],a\fr,a\fg,a\fb ;a\template[a\state]\fr,a\template[a\state]\fg,a\template[a\state]\fb
EntityAlpha a\ent[0],a\falpha#
EntityBlend a\ent[0],a\template[a\state]\fblendmode

xwid#=a\template[0]\fkernx*a\template[0]\fscalex
pos=a\val[0]*xwid-a\xview

If pos>=0 And pos<=a\wid-xwid
EntityAlpha a\ent[1],a\palpha[0]
PositionEntity a\ent[1],a\x+pos-a\wid/2,a\y+a\hei/2-(a\template[0]\fkerny*a\template[0]\fscaley)/2,0


Else
PositionEntity a\ent[1],-xwid,-(a\template[0]\fkerny*a\template[0]\fscaley),0
EntityAlpha a\ent[1],0

EndIf


Case 6; drop down

If a\state<>2

txt$=alphagettext$(a\value$[1],a\value$[0])

If a\ent[2]<>0 Then FreeEntity a\ent[2]:a\ent[2]=0
a\ent[2]=alphafonttextclip(a,a\x,a\y,a\wid,a\hei,a\x+a\wid/2,a\y+a\hei/2,txt$,a\template[0]\font,1,1,a\template[0]\fscalex#,a\template[0]\fscaley#,a\template[0]\fkernx,a\template[0]\fkerny)

EntityColor a\ent[2],a\fr,a\fg,a\fb ;a\template[a\state]\fr,a\template[a\state]\fg,a\template[a\state]\fb
EntityAlpha a\ent[2],a\falpha
EntityBlend a\ent[2],a\template[a\state]\fblendmode

Else

txt$=a\value$[1]

If a\ent[2]<>0 Then FreeEntity a\ent[2]:a\ent[2]=0
a\ent[2]=alphafonttextlines(a,a\x+a\wid/2,a\y+a\val[3]/2,txt$,a\template[0]\font,1,1,a\template[0]\fscalex#,a\template[0]\fscaley#,a\template[0]\fkernx,a\template[0]\fkerny)

EntityColor a\ent[2],a\fr,a\fg,a\fb ;a\template[a\state]\fr,a\template[a\state]\fg,a\template[a\state]\fb
EntityAlpha a\ent[2],a\falpha#
EntityBlend a\ent[2],a\template[a\state]\fblendmode


EndIf


Case 7 ; toggle box


txt$=alphagettext$(a\value$[1],a\value$[0])

If a\ent[0]<>0 Then FreeEntity a\ent[0]
a\ent[0]=alphafonttextclip(a,a\x,a\y,a\wid,a\hei,a\x+a\wid/2,a\y+a\hei/2,txt$,a\template[0]\font,1,1,a\template[0]\fscalex#,a\template[0]\fscaley#,a\template[0]\fkernx,a\template[0]\fkerny)

EntityColor a\ent[0],a\fr,a\fg,a\fb ;a\template[a\state]\fr,a\template[a\state]\fg,a\template[a\state]\fb
EntityAlpha a\ent[0],a\falpha#
EntityBlend a\ent[0],a\template[a\state]\fblendmode

;Case 8
;Case 9
;Case 10
;Case 11

Case 12

txt$=a\value$[1]

If a\ent[1]<>0 Then FreeEntity a\ent[1]

If a\val[3]=0

	a\ent[1]=alphafonttextlinesclip(a,a\x,a\y,a\wid,a\hei,a\x+a\wid/2,a\y-a\yview,txt$,a\template[0]\font,1,0,a\template[0]\fscalex#,a\template[0]\fscaley#,a\template[0]\fkernx,a\template[0]\fkerny)

Else

	a\ent[1]=alphafonttextlinesclip(a,a\x,a\y,Float(a\wid)*0.9,a\hei,a\x+(Float(a\wid)*0.9)/2,a\y-a\yview,txt$,a\template[0]\font,1,0,a\template[0]\fscalex#,a\template[0]\fscaley#,a\template[0]\fkernx,a\template[0]\fkerny)

EndIf

EntityColor a\ent[1],a\fr,a\fg,a\fb ;a\template[a\state]\fr,a\template[a\state]\fg,a\template[a\state]\fb
EntityAlpha a\ent[1],a\falpha#
EntityBlend a\ent[1],a\template[a\state]\fblendmode

fy=Int(a\template[0]\fscaley*a\template[0]\fkerny)
val=a\value[0]
y=a\y+val*fy-a\yview

If y<a\y Or y>a\y+a\hei-fy+1
	a\val[2]=1
Else 
	a\val[2]=0
EndIf

End Select

EndIf


alphagadgetupdateorder(-2)



End Function


Function alphagadgetfade(a.alphagadget)

If a\layer\hide=0 And a\layer\menu=a\layer\menu\gui\menuactive And a\hide=0

If a\typ=0

	da#=(a\template[0]\alpha#-a\alpha[0])/20*alphadelta#
	
	a\alpha#[0]=a\alpha#[0]+da
	EntityAlpha a\e[0],a\alpha[0]

Else

    For n=0 To 2
	
	If n=a\state
	
	da#=(a\template[n]\alpha#-a\alpha[n])/20*alphadelta#
	
	If a\alpha#[2]>=a\template[2]\alpha#-0.05 Then a\fadein=1 Else a\fadein=0
	
	Else
	
	da#=-a\alpha[n]/20*alphadelta#
	
	If a\alpha#[n]<0.005 Then a\alpha#[n]=0
	
	EndIf
	
	a\alpha#[n]=a\alpha#[n]+da
	EntityAlpha a\e[n],a\alpha[n]

	Next

EndIf


da2#=(a\template[a\state]\falpha#-a\falpha)/20*alphadelta#
a\falpha#=a\falpha#+da2

dr#=(a\template[a\state]\fr#-a\fr)/20*alphadelta#
dg#=(a\template[a\state]\fg#-a\fg)/20*alphadelta#
db#=(a\template[a\state]\fb#-a\fb)/20*alphadelta#

a\fr=a\fr#+dr
a\fg=a\fg#+dg
a\fb=a\fb#+db

If a\f<>0
	EntityAlpha a\f,a\falpha
	EntityColor a\f,a\fr,a\fg,a\fb
EndIf


Select a\typ

;Case 0,1

Case 2,3,4

EntityAlpha a\ent[0],a\falpha
EntityColor a\ent[0],a\fr,a\fg,a\fb

If a\state=2

da#=(a\ptemplate[0]\alpha#-a\palpha[0])/20*alphadelta#

a\palpha[0]=a\palpha[0]+da
EntityAlpha a\ent[1],a\palpha[0]

Else

da#=-a\palpha[0]/20*alphadelta#
a\palpha#[0]=a\palpha#[0]+da
EntityAlpha a\ent[1],a\palpha[0]

EndIf


Case 6 ;drop down

EntityAlpha a\ent[2],a\falpha
EntityColor a\ent[2],a\fr,a\fg,a\fb

If a\state=2

da#=(a\ptemplate[0]\alpha#-a\palpha[0])/20*alphadelta#
a\palpha#[0]=a\palpha#[0]+da
EntityAlpha a\ent[0],a\palpha[0]

da#=(a\ptemplate[1]\alpha#-a\palpha[1])/20*alphadelta#
a\palpha#[1]=a\palpha#[1]+da
EntityAlpha a\ent[1],a\palpha[1]

Else

da#=-a\palpha[0]/20*alphadelta#
a\palpha#[0]=a\palpha#[0]+da
EntityAlpha a\ent[0],a\palpha[0]

da#=-a\palpha[1]/20*alphadelta#
a\palpha#[1]=a\palpha#[1]+da
EntityAlpha a\ent[1],a\palpha[1]


EndIf

Case 7

EntityAlpha a\ent[0],a\falpha
EntityColor a\ent[0],a\fr,a\fg,a\fb

Case 8,9,10 ;sliders 

da#=(a\ptemplate[0]\alpha#-a\palpha[0])/20*alphadelta#
a\palpha#[0]=a\palpha#[0]+da
EntityAlpha a\ent[0],a\palpha[0]

Case 11

val=a\value[0]

If val=0

da#=(a\ptemplate[0]\alpha#-a\palpha[0])/20*alphadelta#
a\palpha#[0]=a\palpha#[0]+da
EntityAlpha a\ent[0],a\palpha[0]

da#=-a\palpha[1]/20*alphadelta#
a\palpha#[1]=a\palpha#[1]+da
EntityAlpha a\ent[1],a\palpha[1]

Else

da#=-a\palpha[0]/20*alphadelta#
a\palpha#[0]=a\palpha#[0]+da
EntityAlpha a\ent[0],a\palpha[0]

da#=(a\ptemplate[1]\alpha#-a\palpha[1])/20*alphadelta#
a\palpha#[1]=a\palpha#[1]+da
EntityAlpha a\ent[1],a\palpha[1]

EndIf

Case 12

If a\val[2]=0

da#=(a\ptemplate[0]\alpha#-a\palpha[0])/20*alphadelta#
a\palpha#[0]=a\palpha#[0]+da
EntityAlpha a\ent[0],a\palpha[0]

Else

da#=-a\palpha[0]/20*alphadelta#
a\palpha#[0]=a\palpha#[0]+da
EntityAlpha a\ent[0],a\palpha[0]

EndIf

EntityAlpha a\ent[1],a\falpha
EntityColor a\ent[1],a\fr,a\fg,a\fb

If a\val[3]=1

da#=(a\ptemplate[1]\alpha#-a\palpha[1])/20*alphadelta#
a\palpha#[1]=a\palpha#[1]+da
EntityAlpha a\ent[2],a\palpha[1]

da#=(a\ptemplate[2]\alpha#-a\palpha[2])/20*alphadelta#
a\palpha#[2]=a\palpha#[2]+da
EntityAlpha a\ent[3],a\palpha[2]

EndIf


End Select










Else

a\fadein=0

If a\layer\menu\gui\gadgetactive=a
	If a\typ=6 

		a\state=0
		a\hei=a\val[3]

		txt$=alphagettext$(a\value$[1],a\value$[0])

		If a\ent[2]<>0 Then FreeEntity a\ent[2]
		a\ent[2]=alphafonttextclip(a,a\x,a\y,a\wid,a\hei,a\x+a\wid/2,a\y+a\hei/2,txt$,a\template[0]\font,1,1,a\template[0]\fscalex#,a\template[0]\fscaley#,a\template[0]\fkernx,a\template[0]\fkerny)

		EntityColor a\ent[2],a\template[a\state]\fr,a\template[a\state]\fg,a\template[a\state]\fb
		EntityAlpha a\ent[2],a\falpha	
	
		alphagadgetupdateorder()
		
	EndIf
	
	
	
	a\layer\menu\gui\gadgetactive=Null
EndIf




da#=-a\alpha[0]/20*alphadelta#
a\alpha#[0]=a\alpha#[0]+da
If a\alpha#[0]<0.005 Then a\alpha#[0]=0
EntityAlpha a\e[0],a\alpha[0]

If a\typ>0

da#=-a\alpha[1]/20*alphadelta#
a\alpha#[1]=a\alpha#[1]+da
EntityAlpha a\e[1],a\alpha[1]
da#=-a\alpha[2]/20*alphadelta#
a\alpha#[2]=a\alpha#[2]+da
EntityAlpha a\e[2],a\alpha[2]

EndIf



If a\falpha#<0.005 Then a\falpha#=0

da#=-a\falpha/20*alphadelta#
a\falpha#=a\falpha#+da

If a\f<>0
	EntityAlpha a\f,a\falpha
EndIf


Select a\typ

;Case 0,1

Case 2,3,4

EntityAlpha a\ent[0],a\falpha

da#=-a\palpha[0]/20*alphadelta#
a\palpha#[0]=a\palpha#[0]+da
EntityAlpha a\ent[1],a\palpha[0]


Case 6 ;drop down

EntityAlpha a\ent[2],a\falpha

da#=-a\palpha[0]/20*alphadelta#
a\palpha#[0]=a\palpha#[0]+da
EntityAlpha a\ent[0],a\palpha[0]

da#=-a\palpha[1]/20*alphadelta#
a\palpha#[1]=a\palpha#[1]+da
EntityAlpha a\ent[1],a\palpha[1]

Case 7

EntityAlpha a\ent[0],a\falpha

Case 8,9,10 ;sliders

da#=-a\palpha[0]/20*alphadelta#
a\palpha#[0]=a\palpha#[0]+da
EntityAlpha a\ent[0],a\palpha[0]

Case 11

da#=-a\palpha[0]/20*alphadelta#
a\palpha#[0]=a\palpha#[0]+da
EntityAlpha a\ent[0],a\palpha[0]
da#=-a\palpha[1]/20*alphadelta#
a\palpha#[1]=a\palpha#[1]+da
EntityAlpha a\ent[1],a\palpha[1]

Case 12

da#=-a\palpha[0]/20*alphadelta#
a\palpha#[0]=a\palpha#[0]+da
EntityAlpha a\ent[0],a\palpha[0]
EntityAlpha a\ent[1],a\falpha

If a\val[3]=1

da#=-a\palpha[1]/20*alphadelta#
a\palpha#[1]=a\palpha#[1]+da
EntityAlpha a\ent[2],a\palpha[1]

da#=-a\palpha[2]/20*alphadelta#
a\palpha#[2]=a\palpha#[2]+da
EntityAlpha a\ent[3],a\palpha[2]

EndIf


End Select





EndIf


End Function





Function alphagui()
If alphatimer=0 Then alphatimer=MilliSecs()

alphadelta#=(MilliSecs()-alphatimer)*alphafps
alphatimer=MilliSecs()



alphamousex=MouseX()
alphamousey=MouseY()

If alphamousepointer<>0
	If alphamousepointerhide=0
		PositionEntity alphamousepointer,alphamousex,alphamousey,0
	EndIf
EndIf


alphamouseup=0

If alphamousedown=1
	If MouseDown(1)=False
		alphamouseup=1
	EndIf
EndIf


If alphamouseclick=0

	If MouseDown(1)=1
	
	 	alphamouseclick=1
		alphamousedeactivate=0
	
	EndIf
	
	Else
	
	If alphamouseclick=1
	
		alphamouseclick=2
	
	Else
	
		If MouseDown(1)=False Then alphamouseclick=0
	
	EndIf

EndIf

alphamousedown=MouseDown(1)

alphamousewheel=0

z=MouseZ()

If z<alphamousewheelremember 
alphamousewheel=-1 
ElseIf z>alphamousewheelremember
alphamousewheel=1
EndIf
alphamousewheelremember=z


For g.alphagui=Each alphagui

g\gadgetreleased=Null

g\gadgettouch=Null

m.alphamenu=g\menuactive

gg.alphagadget=g\gadgetactive
a.alphagadget=Last alphagadget

While a.alphagadget<>Null
	
	a\state=0
	
	If g\gadgettouch=Null
		
		  	If a\layer\hide=0
			;If a\typ>0
			If a\layer\menu=m
			If a\hide=0
			
				If alphamousex>=a\x
				If alphamousey>=a\y
				If alphamousex<=a\x+a\wid
				If alphamousey<=a\y+a\hei

				g\gadgettouch=a
				If a\typ>0
                    If alphamousedown=0 Or g\gadgetactive=Null
                    a\state=1
                    EndIf
                    a\fadein=0
			    EndIf
								
				EndIf
				EndIf
				EndIf
				EndIf
				
				If g\gadgetactive=a Then a\state=2
			
			EndIf								
			EndIf
			;EndIf
			EndIf
			
	EndIf
			
	alphagadgetfade(a)

a=Before a	

Wend

gt.alphagadget=g\gadgettouch

If alphamouseclick=1 Then g\gadgettouchclick=g\gadgettouch

If alphamousedeactivate=0
If g\gadgettouchclick=g\gadgettouch
	
	
	
	test=0
	
	If g\gadgettouch<>Null
		
		Select g\gadgettouch\typ
	
		Case 1,2,3,4,5,6,7,11
			If alphamouseup=1 Then test=1
	
		Case 8,9,10,12
			If alphamouseclick=1 Then test=1
			
			If g\gadgetactive<>Null
			If g\gadgetactive\typ=6 Then test=0
			EndIf
				
		End Select
	
	Else
	
		If alphamouseup=1
	
			g\gadgetactive=Null
	
		EndIf
	
	EndIf
	
	If test=1
	
	g\gadgetactive=g\gadgettouch
	
	a.alphagadget=g\gadgetactive
	a\state=2
	
	Select a\typ ;initial values
	
	Case 1
	If a\link<>Null
	g\menuout=g\menuactive
	g\menuactive=a\link
	g\menuin=a\link
	EndIf
		
	Case 2,3,4 ;text/integer/float boxes
	
	a\val[0]=Len(a\value[0])
		
	a\xview=(a\val[0]+1)*a\template[0]\fkernx*a\template[0]\fscalex-a\wid
	If a\xview<0 Then a\xview=0
	alphagadgetupdate(a,0)
	FlushKeys()
	
	Case 6
	a\hei=a\val[2]
	alphagadgetupdate(a,0)

	Case 7
	val=a\value$[0]
	val=val+1
	If val>a\val[0] Then val=0
	a\value$[0]=val
	
	alphagadgetupdate(a,0)

	Case 8
	va#=a\value[0]
	x=a\x+va#*(a\wid-a\val[0])
		
	If alphamousex>=x 
		
		If alphamousex<=x+a\val[0]
			a\val[1]=0
			a\val[2]=alphamousex-x
				
		Else
	
			a\val[1]=1
		
		EndIf
	
	
	Else
		
		a\val[1]=2
		
	EndIf
	
	Case 9
	va#=a\value[0]
	y=a\y+va#*(a\hei-a\val[0])
		
	If alphamousey>=y
		
		If alphamousey<=y+a\val[0]
			a\val[1]=0
			a\val[2]=alphamousey-y
				
		Else
	
			a\val[1]=1
		
		EndIf
	
	
	Else
		
		a\val[1]=2
		
	EndIf
	
	Case 10
	va#=a\value[0]
	x=a\x+va#*(a\wid-a\val[0])
		
	If alphamousex>=x 
		
		If alphamousex<=x+a\val[0]
			a\val[1]=0
			a\val[3]=alphamousex-x
				
		Else
	
			a\val[1]=1
		
		EndIf
	
	
	Else
		
		a\val[1]=2
		
	EndIf
	
	va#=a\value[1]
	y=a\y+va#*(a\hei-a\val[0])
		
	If alphamousey>=y
		
		If alphamousey<=y+a\val[0]
			a\val[2]=0
			a\val[4]=alphamousey-y
				
		Else
	
			a\val[2]=1
		
		EndIf
	
	
	Else
		
		a\val[2]=2
		
	EndIf

	Case 11
	val=a\value[0]
	val=1-val
	a\value[0]=val
	
	
	Case 12
	
	If g\gadgettouch=a
	If alphamousedown=1
		If a\val[3]=0 Or (alphamousex-a\x)<a\wid*0.9
		
		fy=a\template[0]\fscaley*a\template[0]\fkerny
		val=((alphamousey+a\yview)-a\y)/fy
		If val>a\val[0]-1 Then val=a\val[0]-1
		If val<0 Then val=0
		a\value[0]=val
		
		PositionEntity a\ent[0],a\x,a\y+val*fy,0
	
		EndIf
	EndIf
	EndIf
	
	
	
	
	
	End Select
	
	Insert g\gadgetactive After Last alphagadget
			
	alphagadgetupdateorder()
	
	EndIf
	
EndIf
EndIf


If g\gadgetactive<>Null


a.alphagadget=g\gadgetactive

Select g\gadgetactive\typ

Case 1 ;button
If g\gadgetactive\fadein=1

g\gadgetactive=Null

EndIf


Case 2,3,4 ;text/integer/float boxes

ltr = GetKey()

test=0
Select a\typ

Case 2
test=ltr > 31 And ltr <= 255


Case 3
le$=Left$(a\value[0],1)
test=((ltr > 47 And ltr <= 57 And (le$<>"-" Or a\val[0]>0)) Or (ltr=45 And a\val[0]=0 And le$<>"-"))

Case 4
le$=Left$(a\value[0],1)
test=((ltr > 47 And ltr <= 57 And (le$<>"-" Or a\val[0]>0)) Or (ltr=45 And a\val[0]=0 And le$<>"-")) Or (ltr=46 And (le$<>"-" Or a\val[0]>0))


End Select

If test=1
If Len(a\value[0])<Int(a\value[1]) Or Int(a\value[1])=0

If ltr<a\template[0]\font\asciilow Or ltr>a\template[0]\font\asciihigh
ltr=Asc(Upper$(Chr$(ltr)))
EndIf

If ltr<a\template[0]\font\asciilow Or ltr>a\template[0]\font\asciihigh
ltr=Asc(Lower$(Chr$(ltr)))
EndIf

a\value[0]=Left$(a\value[0],a\val[0])+Chr$(ltr)+Right$(a\value[0],Len(a\value[0])-a\val[0])
a\val[0]=a\val[0]+1

xwid#=a\template[0]\fkernx*a\template[0]\fscalex
pos=a\val[0]*xwid-a\xview
If pos<xwid Then a\xview=a\xview-xwid : If a\xview<0 Then a\xview=0 
If pos>a\wid-xwid Then a\xview=a\xview+xwid 

alphagadgetupdate(a,0)

EndIf
EndIf


If KeyDown(14) And MilliSecs()>alphagadgettimer
alphagadgettimer=MilliSecs()+100

If Len(a\value$[0])>0 And a\val[0]>0
a\value[0]=Left$(a\value[0],a\val[0]-1)+Right$(a\value[0],Len(a\value[0])-a\val[0])
a\val[0]=a\val[0]-1

xwid#=a\template[0]\fkernx*a\template[0]\fscalex
pos=a\val[0]*xwid-a\xview
If pos<xwid Then a\xview=a\xview-xwid : If a\xview<0 Then a\xview=0 
If pos>a\wid-xwid Then a\xview=a\xview+xwid 

alphagadgetupdate(a,0)
EndIf
EndIf

If KeyDown(211) And MilliSecs()>alphagadgettimer
alphagadgettimer=MilliSecs()+100

If Len(a\value[0])>0 And a\val[0]<Len(a\value[0])
a\value[0]=Left$(a\value[0],a\val[0])+Right$(a\value[0],Len(a\value[0])-a\val[0]-1)

alphagadgetupdate(a,0)
EndIf
EndIf

If KeyHit(207) 
a\val[0]=Len(a\value[0])

a\xview=(a\val[0]+1)*a\template[0]\fkernx*a\template[0]\fscalex-a\wid
If a\xview<0 Then a\xview=0

alphagadgetupdate(a,0)
EndIf

If KeyHit(199)
a\val[0]=0
a\xview=0
alphagadgetupdate(a,0)
EndIf

If KeyHit(203) 
a\val[0]=a\val[0]-1
If a\val[0]<0
a\val[0]=0
EndIf

xwid#=a\template[0]\fkernx*a\template[0]\fscalex
pos=a\val[0]*xwid-a\xview
If pos<xwid Then a\xview=a\xview-xwid : If a\xview<0 Then a\xview=0 
If pos>a\wid-xwid Then a\xview=a\xview+xwid 

alphagadgetupdate(a,0)
EndIf

If KeyHit(205)
a\val[0]=a\val[0]+1
If a\val[0]>Len(a\value[0])
a\val[0]=Len(a\value[0])
EndIf

xwid#=a\template[0]\fkernx*a\template[0]\fscalex
pos=a\val[0]*xwid-a\xview
If pos<xwid Then a\xview=a\xview-xwid : If a\xview<0 Then a\xview=0 
If pos>a\wid-xwid Then a\xview=a\xview+xwid 

alphagadgetupdate(a,0)
EndIf

If KeyHit(28)
a\xview=0
alphagadgetupdate(a,0)
g\gadgetactive=Null
EndIf




Case 6

If a=g\gadgettouch

fy=a\template[0]\fscaley*a\template[0]\fkerny
yp=a\y+a\val[3]/2-fy/2

val=(alphamousey-yp)/fy

If val<0 Then val=0
If val>a\val[0]-1 Then val=a\val[0]-1


PositionEntity a\ent[1],a\x,yp+val*fy,0
a\value[0]=val

EndIf

If alphamouseclick=1 ;Or (a<>g\gadgettouch And MouseDown(1)=1)

alphamousedeactivate=1

g\gadgetactive=Null

a\state=0
a\hei=a\val[3]


alphagadgetupdate(a,0)

EndIf

;Case 7




Case 8
If alphamouseclick=1
If g\gadgettouch<>a Then g\gadgetactive=Null
EndIf

If alphamousedown=1
va#=a\value[0]

Select a\val[1]

Case 0
If g\gadgetactive=a
va#=Float(((alphamousex-a\val[2])-a\x))/Float((a\wid-a\val[0]))

If va<0 Then va=0
If va>1 Then va=1

EndIf
Case 1

va=va+0.01
If va>1 Then va=1

x=a\x+va#*(a\wid-a\val[0])
If alphamousex<=x+a\val[0]/2
a\val[1]=0:a\val[2]=a\val[0]/2
EndIf

Case 2

va=va-0.01
If va<0 Then va=0

x=a\x+va#*(a\wid-a\val[0])
If alphamousex>=x+a\val[0]/2
a\val[1]=0:a\val[2]=a\val[0]/2
EndIf

End Select

PositionEntity a\ent[0],a\x+va#*(a\wid-a\val[0]),a\y+a\hei/2-a\val[0]/2,0 
a\value[0]=va

Else ;If alphamouseclick=1
If a=g\gadgettouch


	va#=a\value[0]
	x=a\x+va#*(a\wid-a\val[0])
	
	If alphamousex>=x 
	
		If alphamousex<=x+a\val[0]
			a\val[1]=0
			a\val[2]=alphamousex-x
				
		Else
	
			a\val[1]=1
		
		EndIf

	Else

		a\val[1]=2

	EndIf


Else

a\val[1]=0


EndIf
EndIf

Case 9 ; vertical slider

If alphamouseclick=1
If g\gadgettouch<>a Then g\gadgetactive=Null
EndIf

If alphamousedown=1
va#=a\value[0]

Select a\val[1]

Case 0
If g\gadgetactive=a
va#=Float(((alphamousey-a\val[2])-a\y))/Float((a\hei-a\val[0]))

If va<0 Then va=0
If va>1 Then va=1

EndIf
Case 1

va=va+0.01
If va>1 Then va=1

y=a\y+va#*(a\hei-a\val[0])
If alphamousey<=y+a\val[0]/2
a\val[1]=0:a\val[2]=a\val[0]/2
EndIf

Case 2

va=va-0.01
If va<0 Then va=0

y=a\y+va#*(a\hei-a\val[0])
If alphamousey>=y+a\val[0]/2
a\val[1]=0:a\val[2]=a\val[0]/2
EndIf

End Select

PositionEntity a\ent[0],a\x+a\wid/2-a\val[0]/2,a\y+va#*(a\hei-a\val[0]),0 
a\value[0]=va

Else
If a=g\gadgettouch


	va#=a\value[0]
	y=a\y+va#*(a\hei-a\val[0])
	
	If alphamousey>=y 
	
		If alphamousey<=y+a\val[0]
			a\val[1]=0
			a\val[2]=alphamousey-y
				
		Else
	
			a\val[1]=1
		
		EndIf

	Else

		a\val[1]=2

	EndIf


Else

a\val[1]=0


EndIf
EndIf



Case 10 ;h/v-slider
If alphamouseclick=1
If g\gadgettouch<>a Then g\gadgetactive=Null
EndIf

If alphamousedown=1
va#=a\value[0]

Select a\val[1]

Case 0
If g\gadgetactive=a
va#=Float(((alphamousex-a\val[3])-a\x))/Float((a\wid-a\val[0]))

If va<0 Then va=0
If va>1 Then va=1

EndIf
Case 1

va=va+0.01
If va>1 Then va=1

x=a\x+va#*(a\wid-a\val[0])
If alphamousex<=x+a\val[0]/2
a\val[1]=0:a\val[3]=a\val[0]/2
EndIf

Case 2

va=va-0.01
If va<0 Then va=0

x=a\x+va#*(a\wid-a\val[0])
If alphamousex>=x+a\val[0]/2
a\val[1]=0:a\val[3]=a\val[0]/2
EndIf

End Select

va2#=a\value[1]

Select a\val[2]

Case 0
If g\gadgetactive=a
va2#=Float(((alphamousey-a\val[4])-a\y))/Float((a\hei-a\val[0]))

If va2<0 Then va2=0
If va2>1 Then va2=1

EndIf
Case 1

va2=va2+0.01
If va2>1 Then va2=1

y=a\y+va2#*(a\hei-a\val[0])
If alphamousey<=y+a\val[0]/2
a\val[2]=0:a\val[4]=a\val[0]/2
EndIf

Case 2

va2=va2-0.01
If va2<0 Then va2=0

y=a\y+va2#*(a\hei-a\val[0])
If alphamousey>=y+a\val[0]/2
a\val[2]=0:a\val[4]=a\val[0]/2
EndIf

End Select

a\value[0]=va
a\value[1]=va2

PositionEntity a\ent[0],a\x+va#*(a\wid-a\val[0]),a\y+va2#*(a\hei-a\val[0]),0


Else
If a=g\gadgettouch

	va#=a\value[0]
	x=a\x+va#*(a\wid-a\val[0])
	
	If alphamousex>=x 
	
		If alphamousex<=x+a\val[0]
			a\val[1]=0
			a\val[2]=alphamousex-x
				
		Else
	
			a\val[1]=1
		
		EndIf

	Else

		a\val[1]=2

	EndIf
	
	
	
	va2#=a\value[1]
	y=a\y+va2#*(a\hei-a\val[0])
	
	If alphamousey>=y 
	
		If alphamousey<=y+a\val[0]
			a\val[2]=0
			a\val[4]=alphamousey-y
				
		Else
	
			a\val[2]=1
		
		EndIf

	Else

		a\val[2]=2

	EndIf
	
	
	
	
	
	
	
	


Else

a\val[1]=0


EndIf
EndIf

 

Case 12

If g\gadgettouch=a
fy=Int(a\template[0]\fscaley*a\template[0]\fkerny)

If alphamouseup=1 Then g\gadgetreleased=a


If alphamousedown=1

If a\val[3]=0 Or (alphamousex-a\x)<Float(a\wid)*0.9
;**********





If alphamouseclick=1 Then a\palpha[0]=0:EntityAlpha a\ent[0],0

val=((alphamousey+a\yview)-a\y)/fy
If val>a\val[0]-1 Then val=a\val[0]-1
If val<0 Then val=0

a\value[0]=val

y=a\y+val*fy-a\yview

If y<a\y Or y>a\y+a\hei-fy+1
	a\val[2]=1
Else 
	a\val[2]=0
	PositionEntity a\ent[0],a\x,y,0
EndIf

Else

a\yview=(Float((alphamousey-a\val[4]/2)-a\y)/Float((a\hei-1)-a\val[4]))*Float((a\val[1]-(a\hei)))
If a\yview>a\val[1]-a\hei+1 Then a\yview=a\val[1]-a\hei+1
If a\yview<0 Then a\yview=0

val=a\value[0]

y=a\y+val*fy-a\yview

If y<a\y Or y>a\y+a\hei-fy+1
	a\val[2]=1
Else 
	a\val[2]=0
	PositionEntity a\ent[0],a\x,y,0
EndIf

y=Float( (a\yview)/Float((a\val[1]-(a\hei))) )*Float((a\hei-1)-a\val[4])
If a\ent[3]<>0 Then PositionEntity a\ent[3],a\x+Float(a\wid)*0.9,a\y+y,0

alphagadgetupdate(a,0)





EndIf


;********
EndIf




If a\val[3]=1



If alphamousewheel=1

a\yview=a\yview-fy
If a\yview<0 Then a\yview=0

alphagadgetupdate(a,0)

val=a\value[0]

y=a\y+val*fy-a\yview

If y<a\y Or y>a\y+a\hei-fy+1
	a\val[2]=1
Else 
	a\val[2]=0
	PositionEntity a\ent[0],a\x,y,0
EndIf

		
		y=Float( (a\yview)/Float((a\val[1]-(a\hei))) )*Float((a\hei-1)-a\val[4])
		
		If a\ent[3]<>0 Then PositionEntity a\ent[3],a\x+Float(a\wid)*0.9,a\y+y,0
		
EndIf

If alphamousewheel=-1 

a\yview=a\yview+fy
If a\yview>a\val[1]-a\hei+1 Then a\yview=a\val[1]-a\hei+1

alphagadgetupdate(a,0)

val=a\value[0]

y=a\y+val*fy-a\yview

If y<a\y Or y>a\y+a\hei-fy+1
	a\val[2]=1
Else 
	a\val[2]=0
	PositionEntity a\ent[0],a\x,y,0
EndIf

		
		y=Float( (a\yview)/Float((a\val[1]-(a\hei))) )*Float((a\hei-1)-a\val[4])
		
		If a\ent[3]<>0 Then PositionEntity a\ent[3],a\x+Float(a\wid)*0.9,a\y+y,0
	

EndIf



EndIf



EndIf

















End Select
EndIf
/*
If g\gadgetreleased=Null
If gg<>Null
;If g\gadgetactive<>gg Or (alphamouseup=1 And g\gadgetactive=gg And g\gadgettouch=gg) Then g\gadgetreleased=gg
If g\gadgetactive<>gg Then g\gadgetreleased=gg
EndIf
EndIf

;If g\gadgetactive<>Null And alphamouseup=1 Then g\gadgetreleased=g\gadgetactive
*/

; TODO
If gt<>Null
    If gt\typ=1
        If g\gadgetreleased=Null
            If alphamouseup=1
                g\gadgetreleased=gt
            EndIf
        EndIf
    ElseIf g\gadgetreleased=Null
        If (alphamouseup=1 And g\gadgetactive=gg And g\gadgettouch=gg)
            g\gadgetreleased=gg
        EndIf
    EndIf
EndIf

Next


End Function

Function alphasettext(id$,txt$,txtpos=-1) ;,value1$="",value2$="")
For a.alphagadget=Each alphagadget
	If a\id$=id$

		If txtpos>-1 Then a\txtpos=txtpos
		a\txt$=txt$
		alphagadgetupdate(a,1)
		If txt$="" Then a\f=0
		
		Return
	
	EndIf
Next
End Function

Function alphasetvalue(id$,value1$,value2$="/*-!#?%&/()")
For a.alphagadget=Each alphagadget
	If a\id$=id$


;If value1$<>"" Then 
a\value$[0]=value1$

If value2$<>"/*-!#?%&/()" Then
    a\value$[1]=value2$
EndIf

Select a\typ

Case 2,3,4
a\val[0]=Len(a\value[0])

Case 6
ScaleMesh a\ent[0],1/Float(a\wid),1/Float(a\val[1]),1

a\hei=a\val[3]
a\val[0]=alphacounttext(a\value$[1])
a\val[1]=a\val[0]*a\template[0]\fscaley*a\template[0]\fkerny
fy=a\template[0]\fscaley*a\template[0]\fkerny
a\val[2]=(a\hei/2-fy/2)+a\val[1]
a\val[3]=a\hei

ScaleMesh a\ent[0],a\wid,a\val[1],1

val=a\value[0]
If val>a\val[0]-1 Then val=a\val[0]-1 : a\value[0]=val

Case 7
a\val[0]=alphacounttext(a\value$[1])-1
val=a\value[0]
If val>a\val[0] Then val=a\val[0] : a\value[0]=val

Case 8
size=a\wid/2
If a\hei<a\wid Then size=a\hei
a\val[0]=size
va#=a\value[0]
PositionEntity a\ent[0],a\x+va#*(a\wid-a\val[0]),a\y+a\hei/2-a\val[0]/2,0

Case 9

size=a\hei/2
If a\wid<a\hei Then size=a\wid
a\val[0]=size
va#=a\value[0]
PositionEntity a\ent[0],a\x+a\wid/2-a\val[0]/2,a\y+va#*(a\hei-a\val[0]),0 

Case 10
size=a\hei
If a\wid<a\hei Then size=a\wid
a\val[0]=size*0.33
va#=a\value[0]
va2#=a\value[1]
PositionEntity a\ent[0],a\x+va#*(a\wid-a\val[0]),a\y+va2#*(a\hei-a\val[0]),0

;Case 11

Case 12
a\yview=0
a\val[0]=alphacounttext(a\value$[1])
a\val[1]=a\val[0]*a\template[0]\fscaley*a\template[0]\fkerny
alphagadgetresize(a,a\wid,a\hei)

End Select


;If value1$<>"" Or value2$<>""
alphagadgetupdate(a,0)
;EndIf

Return

EndIf
Next

End Function

Function alphagetvalue$(id$,num=0)
For a.alphagadget=Each alphagadget
	If a\id$=id$
		Return a\value$[num]
	EndIf
Next
End Function

Function alphagetselectedtext$(id$)
For a.alphagadget=Each alphagadget
	If a\id$=id$
		Return alphagettext$(a\value$[1],Int(a\value[0]))   
	EndIf
Next
End Function



Function alphagetactive$(guibank=0)
If guibank=0
	For g.alphagui=Each alphagui
		If g\gadgetactive<>Null
			Return g\gadgetactive\id$
		EndIf
	Next
Else
g.alphagui=Object.alphagui(guibank)
	If g=Null Then Return
	If g\gadgetactive<>Null
		Return g\gadgetactive\id$
	EndIf
EndIf

End Function

Function alphasetactive(id$)
For a.alphagadget=Each alphagadget
	If a\id$=id$
		a\gui\gadgetactive=a
		Return
	EndIf
Next
End Function

Function alphagetvalueactive$(num=0,guibank=0)
If guibank=0
	For g.alphagui=Each alphagui
		If g\gadgetactive<>Null
			Return g\gadgetactive\value$[num]
		EndIf
	Next
Else
	g.alphagui=Object.alphagui(guibank)
	If g=Null Then Return
	If g\gadgetactive<>Null
		Return g\gadgetactive\value$[num]
	EndIf
EndIf
End Function

Function alphagetvaluereleased$(num=0,guibank=0)
If guibank=0
	For g.alphagui=Each alphagui
		If g\gadgetreleased<>Null
			Return g\gadgetreleased\value$[num]
		EndIf
	Next
Else
	g.alphagui=Object.alphagui(guibank)
	If g=Null Then Return
	If g\gadgetreleased<>Null
		Return g\gadgetreleased\value$[num]
	EndIf
EndIf
End Function

Function alphagettouched$(guibank=0)
If guibank=0
	For g.alphagui=Each alphagui
		If g\gadgettouch<>Null
			Return g\gadgettouch\id$
		EndIf
	Next
Else
	g.alphagui=Object.alphagui(guibank)
	If g=Null Then Return
	If g\gadgettouch<>Null
		Return g\gadgettouch\id$
	EndIf
EndIf

End Function

Function alphagetpressed$(guibank=0)
If alphamousedown=1
	If guibank=0
		For g.alphagui=Each alphagui
			If g\gadgettouch<>Null
				Return g\gadgettouch\id$
			EndIf
		Next
	Else
		g.alphagui=Object.alphagui(guibank)
		If g=Null Then Return
		If g\gadgettouch<>Null
			Return g\gadgettouch\id$
		EndIf
	EndIf
EndIf
End Function

Function alphagetreleased$(guibank=0)
If guibank=0
For g.alphagui=Each alphagui
	If g\gadgetreleased<>Null
		gg.alphagadget=g\gadgetreleased
		;g\gadgetreleased=Null
		Return gg\id$
	EndIf
Next
Else
	g.alphagui=Object.alphagui(guibank)
	If g=Null Then Return
	
	If g\gadgetreleased<>Null
		gg.alphagadget=g\gadgetreleased
		;g\gadgetreleased=Null
		Return gg\id$
	EndIf
	
EndIf
End Function

Function alphahide(id$)
For a.alphagadget=Each alphagadget
	If a\id$=id$
		a\hide=1
		Return
	EndIf
Next
End Function

Function alphashow(id$)
For a.alphagadget=Each alphagadget
	If a\id$=id$
		a\hide=0
		Return
	EndIf
Next
End Function

Function alphamove(id$,x,y)
For a.alphagadget=Each alphagadget
	If a\id$=id$
		alphagadgetmove(a,x,y)
		Return
	EndIf
Next
End Function

Function alpharesize(id$,wid,hei)
For a.alphagadget=Each alphagadget
	If a\id$=id$
		alphagadgetresize(a,wid,hei)
		Return
	EndIf
Next
End Function

Function alphagethandle.alphagadget(id$)
For a.alphagadget=Each alphagadget
	If a\id$=id$
		Return a
	EndIf
Next
End Function


Function alphatext(fontid$,xss,yss,txtt$,xcen=0,ycen=0,xscale#=1,yscale#=1,kernx=0,kerny=0)
For f.alphafont=Each alphafont

If f\name$=fontid$

If kernx=0 Then kernx=f\kernx
If kerny=0 Then kerny=f\kerny

xresi#=1/xscale#
yresi#=1/yscale#

dx=-(f\meshwid-kernx)/2
dy=-(f\meshhei-kerny)/2

m=CreateMesh(alphacamerapivot)

y=y+dy
ys=yss


If ycen=1

y=y-kerny/2

EndIf


bn=0:nm=0
Repeat
hen2=Instr(txtt$,"|",nm+1)
hen=hen2-nm
txt$=Mid$(txtt$,nm+1,hen-1)

l=Len(txt$)

xs=xss
x=dx

If xcen=1

x=x-(l*kernx)/2

EndIf




For n=1 To l
char=Asc(Mid$(txt$,n,1))
me=f\char[char]

If me<>0
If char<>32
PositionMesh me,xs*xresi+x,ys*yresi+y,0
ScaleMesh me,xscale,yscale,1
AddMesh me,m
ScaleMesh me,xresi,yresi,1
PositionMesh me,-(xs*xresi+x),-(ys*yresi+y),0
EndIf
EndIf

x=x+kernx

Next



nm=nm+hen
bn=bn+1
y=y+kerny
Until hen2=0

Return m

EndIf
Next

End Function

Function alphasprite(wid,hei,image$="",flags=1,r=255,g=255,b=255,alpha#=1)

m=alphacreatesprite(alphacamerapivot,wid,hei)
EntityColor m,r,g,b
EntityAlpha m,alpha#

If image$<>""
	t=LoadTexture(image$,flags)
	EntityTexture m,t
	FreeTexture t
EndIf

Return m
End Function