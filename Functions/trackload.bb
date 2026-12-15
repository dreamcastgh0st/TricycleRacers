Function trackload%(arg0$, arg1%)
    Local local0.bezier
    Local local1%
    Local local2$
    Local local3%
    Local local4%
    Local local5%
    Local local6%
    Local local7%
    Local local8%
    Local local9.obj
    Local local10.powerup
    Local local11.light
    trackdelete()
    For local0 = Each bezier
        bezierdelete(local0)
    Next
    objectdeleteall()
    powerupdeleteall()
    weapondeleteall()
    local1 = readfile(arg0)
    local2 = readline(local1)
    If (local2 <> "RacerTrack") Then
        closefile(local1)
        Return $00
    EndIf
    tracksky = (Int readline(local1))
    trackground = (Int readline(local1))
    trackweather = (Int readline(local1))
    trackfogcolorr = (Int readline(local1))
    trackfogcolorg = (Int readline(local1))
    trackfogcolorb = (Int readline(local1))
    trackfogintensity = (Float readline(local1))
    trackbrush = (Int readline(local1))
    trackbrushwall = (Int readline(local1))
    trackwidth = (Float readline(local1))
    trackheight = (Float readline(local1))
    tracksec = (Float readline(local1))
    tracklighttype = (Int readline(local1))
    tracklightsec = (Int readline(local1))
    local3 = (Int readline(local1))
    For local4 = $01 To local3 Step $01
        local0 = (New bezier)
        For local5 = $00 To $03 Step $01
            local0\px[local5] = (Float readline(local1))
            local0\pz[local5] = (Float readline(local1))
        Next
        If (arg1 = $01) Then
            bezieraddto(local0)
        EndIf
    Next
    For local0 = Each bezier
        local0\Field4 = bezierfindload((Int readline(local1)))
        local0\Field5 = bezierfindload((Int readline(local1)))
        local0\len = bezierlength(local0)
    Next
    For local6 = $00 To $FF Step $01
        For local7 = $00 To $FF Step $01
            worldheight(local6, local7) = (Float readline(local1))
        Next
    Next
    local8 = (Int readline(local1))
    For local4 = $01 To local8 Step $01
        local9 = (New obj)
        local9\Field0 = (Int readline(local1))
        local9\Field1 = (Float readline(local1))
        local9\Field2 = (Float readline(local1))
        local9\Field3 = (Float readline(local1))
        local9\Field4 = (Float readline(local1))
        local9\Field5 = (Float readline(local1))
        local9\Field6 = (Int readline(local1))
        objectaddto(local9, $01)
    Next
    local8 = (Int readline(local1))
    For local4 = $01 To local8 Step $01
        local10 = (New powerup)
        local10\Field4 = (Int readline(local1))
        local10\Field0 = (Float readline(local1))
        local10\Field1 = (Float readline(local1))
        local10\Field2 = (Float readline(local1))
        powerupaddto(local10)
    Next
    local8 = (Int readline(local1))
    For local4 = $01 To local8 Step $01
        local11 = (New light)
        local11\Field0 = (Float readline(local1))
        local11\Field1 = (Float readline(local1))
        local11\Field2 = (Float readline(local1))
        local11\Field3 = (Float readline(local1))
        local11\Field4 = (Int readline(local1))
        local11\Field5 = (Int readline(local1))
        local11\Field6 = (Int readline(local1))
        local11\Field7 = (Int readline(local1))
    Next
    closefile(local1)
    worldnew(tracksky, trackground, $01)
    objectupdate()
    For local6 = $00 To $FF Step $01
        For local7 = $00 To $FF Step $01
            modifyterrain(worldterrain, local6, local7, worldheight(local6, local7))
        Next
    Next
    For b.bezier = Each bezier
        For num = 0 To 3
            b\py[num] = ((terrainheight(worldterrain, (Int (b\px[num] / 4.0)), (Int (b\pz[num] / 4.0))) * 128.0) + -32.0)
        Next
    Next
    trackloadtextures()
    trackupdate()
    lightentity(track, $40, $40, $40)
    lightentity(trackwall, $40, $40, $40)
    entitypickmode(track, $02, $01)
    entitypickmode(trackwall, $02, $01)
    poweruprepositionshadow()
    Return $00
End Function
