Dialect "secure"

Global fadeblue%
Global fadecamera%
Global fadecomplete%
Global fadecurrent#
Global fadedir%
Global fadeentity%
Global fadegreen%
Global fadered%
Global fadetimer%

Function fadedelete%()
    If (fadeentity <> $00) Then
        freeentity(fadeentity)
        fadeentity = $00
    EndIf
    If (fadecamera <> $00) Then
        freeentity(fadecamera)
        fadecamera = $00
    EndIf
    Return $00
End Function

Function fadenew%(arg0%, arg1%, arg2%, arg3%)
    Local local0%
    If (fadecomplete = $00) Then
        Return $00
    EndIf
    fadecomplete = $00
    fadedelete()
    fadecamera = createcamera($00)
    cameraclsmode(fadecamera, $00, $01)
    camerarange(fadecamera, 1.0, 2.0)
    entityorder(fadecamera, $FFFFFC18)
    positionentity(fadecamera, 4096.0, 4096.0, 4096.0, $00)
    fadeentity = createmesh($00)
    local0 = createsurface(fadeentity, $00)
    addvertex(local0, -1.0, -1.0, 0.0, 0.0, 0.0, 1.0)
    addvertex(local0, 1.0, -1.0, 0.0, 0.0, 0.0, 1.0)
    addvertex(local0, -1.0, 1.0, 0.0, 0.0, 0.0, 1.0)
    addvertex(local0, 1.0, 1.0, 0.0, 0.0, 0.0, 1.0)
    addtriangle(local0, $00, $02, $03)
    addtriangle(local0, $00, $03, $01)
    entitycolor(fadeentity, (Float arg1), (Float arg2), (Float arg3))
    positionentity(fadeentity, 4096.0, 4096.0, 4097.0, $00)
    If (arg0 = fadedir) Then
        If (arg0 = $00) Then
            fadecurrent = 1.0
        Else
            fadecurrent = 0.0
        EndIf
    EndIf
    entityalpha(fadeentity, fadecurrent)
    fadedir = arg0
    fadetimer = millisecs()
    Return $00
End Function

Function fadeupdate%()
    Local local0#
    If (fadecomplete > $00) Then
        Return $00
    EndIf
    If (fadetimer = $00) Then
        fadetimer = millisecs()
    EndIf
    local0 = ((Float (millisecs() - fadetimer)) * 0.001)
    fadetimer = millisecs()
    If (fadedir = $00) Then
        fadecurrent = (fadecurrent - local0)
        entityalpha(fadeentity, fadecurrent)
        If (0.0 > fadecurrent) Then
            fadecurrent = 0.0
            fadecomplete = $01
            fadedelete()
        EndIf
    Else
        fadecurrent = (fadecurrent + local0)
        entityalpha(fadeentity, fadecurrent)
        If (1.0 < fadecurrent) Then
            fadecurrent = 1.0
            fadecomplete = $02
            fadedelete()
        EndIf
    EndIf
    Return $00
End Function
