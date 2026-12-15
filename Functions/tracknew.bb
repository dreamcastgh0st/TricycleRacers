Function tracknew%(arg0%, arg1%, arg2#, arg3#, arg4#, arg5%, arg6%)
    Local local0%
    Local local1%
    Local local2%
    Local local3#
    Local local4#
    Local local5%
    Local local6%
    Local local7#
    Local local8%
    Local local9%
    Local local10.bezier
    Local local11#
    Local local12#
    Local local13#
    Local local14#
    Local local15#
    Local local16#
    Local local17#
    Local local18#
    Local local19#
    Local local20#
    Local local21#
    Local local22#
    Local local23#
    Local local24#
    Local local25#
    Local local26#
    Local local27%
    Local local28.trackpiece
    Local local29%
    Local local30#
    Local local31#
    Local local32#
    Local local33#
    Local local34#
    Local local35#
    Local local36#
    Local local37#
    Local local38#
    Local local39#
    Local local40#
    Local local41#
    Local local42#
    Local local43#
    Local local44#
    Local local45%
    Local local46#
    Local local47.bezier
    Local local48.bezier
    Local local49#
    Local local50%
    Local local51%
    Local local52#
    Local local53%
    Local local54%
    Local local55.trackpiece
    Delete Each trackpiece
    Delete Each light
    Delete Each lightdirectx
    tracklength = $00
    temptrackvar = $00
    trackdelete()
    trackbrush = arg0
    trackbrushwall = arg1
    trackwidth = arg2
    trackheight = arg3
    tracksec = arg4
    tracklighttype = arg5
    tracklightsec = arg6
    track = createmesh($00)
    local0 = createsurface(track, tracktexture)
    local1 = createsurface(track, tracktexture)
    trackwall = createmesh($00)
    local2 = createsurface(trackwall, trackwalltexture)
    If (tracklighttype > $FFFFFFFF) Then
        tracklights = createmesh($00)
        entitytexture(tracklights, tracklighttexture(tracklighttype), $00, $00)
    EndIf
    local3 = arg2
    local4 = (local3 / 2.0)
    local5 = $FFFFFFFD
    local6 = $FFFFFFFC
    local7 = -0.1
    local8 = createpivot($00)
    local9 = createpivot($00)
    local10 = (First bezier)
    local11 = -0.01
    local12 = ((((((3.0 * local10\px[$02]) * ((1.0 - local11) ^ 2.0)) * local11) + (((1.0 - local11) ^ 3.0) * local10\px[$00])) + (((3.0 * local10\px[$03]) * (1.0 - local11)) * (local11 ^ 2.0))) + ((local11 ^ 3.0) * local10\px[$01]))
    local13 = ((((((3.0 * local10\pz[$02]) * ((1.0 - local11) ^ 2.0)) * local11) + (((1.0 - local11) ^ 3.0) * local10\pz[$00])) + (((3.0 * local10\pz[$03]) * (1.0 - local11)) * (local11 ^ 2.0))) + ((local11 ^ 3.0) * local10\pz[$01]))
    bezheight# = ((((((3.0 * local10\py[$02]) * ((1.0 - local11) ^ 2.0)) * local11) + (((1.0 - local11) ^ 3.0) * local10\py[$00])) + (((3.0 * local10\py[$03]) * (1.0 - local11)) * (local11 ^ 2.0))) + ((local11 ^ 3.0) * local10\py[$01]))
    local14 = ((terrainheight(worldterrain, (Int (local12 / 4.0)), (Int (local13 / 4.0))) * 128.0) + -32.0)
    local15 = terrainy(worldterrain, local12, local14, local13)
    For local10 = Each bezier
        local11 = 0.0
        Repeat
            local16 = ((((((3.0 * local10\px[$02]) * ((1.0 - local11) ^ 2.0)) * local11) + (((1.0 - local11) ^ 3.0) * local10\px[$00])) + (((3.0 * local10\px[$03]) * (1.0 - local11)) * (local11 ^ 2.0))) + ((local11 ^ 3.0) * local10\px[$01]))
            local17 = ((((((3.0 * local10\pz[$02]) * ((1.0 - local11) ^ 2.0)) * local11) + (((1.0 - local11) ^ 3.0) * local10\pz[$00])) + (((3.0 * local10\pz[$03]) * (1.0 - local11)) * (local11 ^ 2.0))) + ((local11 ^ 3.0) * local10\pz[$01]))
            bezheight# = ((((((3.0 * local10\py[$02]) * ((1.0 - local11) ^ 2.0)) * local11) + (((1.0 - local11) ^ 3.0) * local10\py[$00])) + (((3.0 * local10\py[$03]) * (1.0 - local11)) * (local11 ^ 2.0))) + ((local11 ^ 3.0) * local10\py[$01]))
            local14 = ((terrainheight(worldterrain, (Int (local16 / 4.0)), (Int (local17 / 4.0))) * 128.0) + -32.0)
            local18 = terrainy(worldterrain, local16, local14, local17)
            local19 = (local12 - local16)
            local20 = (local15 - local18)
            local21 = (local13 - local17)
            local22 = sqr((((local19 * local19) + (local20 * local20)) + (local21 * local21)))
            If (arg4 < local22) Then
                local22 = sqr(((local19 * local19) + (local21 * local21)))
                local23 = atan2(local20, local22)
                tracklastangle = atan2(local19, (- local21))
                rotateentity(local8, local23, tracklastangle, 0.0, $00)
                local24 = local18
                positionentity(local8, local16, local24, local17, $00)
                local25 = (- local4)
                Repeat
                    tformpoint(local25, 0.0, 0.0, local8, $00)
                    local14 = ((terrainheight(worldterrain, (Int (tformedx() / 4.0)), (Int (tformedz() / 4.0))) * 128.0) + -32.0)
                    local26 = terrainy(worldterrain, tformedx(), local14, tformedz())
                    If (local24 < local26) Then
                        local24 = local26
                    EndIf
                    local25 = ((local4 / 4.0) + local25)
                Until (local25 >= ((local4 / 4.0) + local4))
                If (0.0 > local24) Then
                    local24 = 0.0
                EndIf
                positionentity(local8, local16, local24, local17)
                ;positionentity(local8, local16, bezheight, local17)
                If (local27 = $00) Then
                    local7 = (local7 + 0.1)
                    If (0.9 < local7) Then
                        local7 = 1.0
                        local27 = $01
                    EndIf
                Else
                    local7 = (local7 - 0.1)
                    If (0.1 > local7) Then
                        local7 = 0.0
                        local27 = $00
                    EndIf
                EndIf
                tformpoint((- local4), 1.0, 0.0, local8, $00)
                addvertex(local0, tformedx(), tformedy(), tformedz(), 0.0, local7, 1.0)
                addvertex(local1, tformedx(), tformedy(), tformedz(), 0.0, local7, 1.0)
                tformpoint(0.0, 1.0, 0.0, local8, $00)
                addvertex(local0, tformedx(), tformedy(), tformedz(), 0.5, local7, 1.0)
                addvertex(local1, tformedx(), tformedy(), tformedz(), 0.5, local7, 1.0)
                tformpoint(local4, 1.0, 0.0, local8, $00)
                addvertex(local0, tformedx(), tformedy(), tformedz(), 1.0, local7, 1.0)
                addvertex(local1, tformedx(), tformedy(), tformedz(), 1.0, local7, 1.0)
                If (local5 > $FFFFFFFD) Then
                    addtriangle(local0, (local5 + $03), (local5 + $01), local5)
                    addtriangle(local0, (local5 + $03), (local5 + $04), (local5 + $01))
                    addtriangle(local0, (local5 + $04), (local5 + $02), (local5 + $01))
                    addtriangle(local0, (local5 + $04), (local5 + $05), (local5 + $02))
                    local28 = (New trackpiece)
                    local28\Field0 = ((((vertexx(local0, local5) + vertexx(local0, (local5 + $02))) + vertexx(local0, (local5 + $03))) + vertexx(local0, (local5 + $05))) / 4.0)
                    local28\Field1 = ((((vertexy(local0, local5) + vertexy(local0, (local5 + $02))) + vertexy(local0, (local5 + $03))) + vertexy(local0, (local5 + $05))) / 4.0)
                    local28\Field2 = ((((vertexz(local0, local5) + vertexz(local0, (local5 + $02))) + vertexz(local0, (local5 + $03))) + vertexz(local0, (local5 + $05))) / 4.0)
                    tracklength = (tracklength + $01)
                    local28\Field8 = tracklength
                    local28\Field6 = tracklastangle
                    If (tracklighttype > $FFFFFFFF) Then
                        If (local29 >= tracklightsec) Then
                            local30 = (vertexx(local0, (local5 + $03)) - vertexx(local0, local5))
                            local31 = (vertexy(local0, (local5 + $03)) - vertexy(local0, local5))
                            local32 = (vertexz(local0, (local5 + $03)) - vertexz(local0, local5))
                            local33 = (vertexx(local0, (local5 + $01)) - vertexx(local0, local5))
                            local34 = (vertexy(local0, (local5 + $01)) - vertexy(local0, local5))
                            local35 = (vertexz(local0, (local5 + $01)) - vertexz(local0, local5))
                            local36 = ((local31 * local35) - (local34 * local32))
                            local37 = ((local32 * local33) - (local35 * local30))
                            local38 = ((local30 * local34) - (local33 * local31))
                            aligntovector(local9, local36, local37, local38, $02, 1.0)
                            local39 = entitypitch(local9, $00)
                            local40 = entityyaw(local9, $00)
                            local41 = entityroll(local9, $00)
                            local19 = ((vertexx(local0, local5) + vertexx(local0, (local5 + $03))) / 2.0)
                            local20 = ((vertexy(local0, local5) + vertexy(local0, (local5 + $03))) / 2.0)
                            local21 = ((vertexz(local0, local5) + vertexz(local0, (local5 + $03))) / 2.0)
                            positionentity(local9, local19, local20, local21, $00)
                            rotateentity(local9, local39, local40, local41, $00)
                            turnentity(local9, 0.0, (tracklastangle - 90.0), 0.0, $00)
                            tformpoint(tracklightpos(tracklighttype, $00), tracklightpos(tracklighttype, $01), tracklightpos(tracklighttype, $02), local9, $00)
                            local42 = tformedx()
                            local43 = tformedy()
                            local44 = tformedz()
                            lightnew(local42, local43, local44, tracklightpos(tracklighttype, $03), $FF, $FF, $FF)
                            rotateentity(local9, 0.0, 0.0, 0.0, $00)
                            local45 = copymesh(tracklight(tracklighttype), $00)
                            rotatemesh(local45, 0.0, (tracklastangle - 90.0), 0.0)
                            rotatemesh(local45, local39, local40, local41)
                            positionmesh(local45, local19, local20, local21)
                            addmesh(local45, tracklights)
                            freeentity(local45)
                            local19 = ((vertexx(local0, (local5 + $02)) + vertexx(local0, (local5 + $05))) / 2.0)
                            local20 = ((vertexy(local0, (local5 + $02)) + vertexy(local0, (local5 + $05))) / 2.0)
                            local21 = ((vertexz(local0, (local5 + $02)) + vertexz(local0, (local5 + $05))) / 2.0)
                            positionentity(local9, local19, local20, local21, $00)
                            rotateentity(local9, local39, local40, local41, $00)
                            turnentity(local9, 0.0, (tracklastangle + 90.0), 0.0, $00)
                            tformpoint(tracklightpos(tracklighttype, $00), tracklightpos(tracklighttype, $01), tracklightpos(tracklighttype, $02), local9, $00)
                            lightnew(tformedx(), tformedy(), tformedz(), tracklightpos(tracklighttype, $03), $FF, $FF, $FF)
                            local42 = (local42 + tformedx())
                            local43 = (local43 + tformedy())
                            local44 = (local44 + tformedz())
                            lightdirectxnew((local42 / 2.0), (local43 / 2.0), (local44 / 2.0), (tracklightpos(tracklighttype, $03) / 2.0), $FF, $FF, $FF)
                            rotateentity(local9, 0.0, 0.0, 0.0, $00)
                            local45 = copymesh(tracklight(tracklighttype), $00)
                            rotatemesh(local45, 0.0, (tracklastangle + 90.0), 0.0)
                            rotatemesh(local45, local39, local40, local41)
                            positionmesh(local45, local19, local20, local21)
                            addmesh(local45, tracklights)
                            freeentity(local45)
                            local29 = $00
                        EndIf
                        local29 = (local29 + $01)
                    EndIf
                EndIf
                local46 = (2.0 - local46)
                tformpoint((- local4), 1.0, 0.0, local8, $00)
                addvertex(local2, tformedx(), tformedy(), tformedz(), local46, 1.0, 1.0)
                tformpoint((- local4), (1.0 + arg3), 0.0, local8, $00)
                addvertex(local2, tformedx(), tformedy(), tformedz(), local46, 0.0, 1.0)
                tformpoint(local4, 1.0, 0.0, local8, $00)
                addvertex(local2, tformedx(), tformedy(), tformedz(), local46, 1.0, 1.0)
                tformpoint(local4, (1.0 + arg3), 0.0, local8, $00)
                addvertex(local2, tformedx(), tformedy(), tformedz(), local46, 0.0, 1.0)
                If (local6 > $FFFFFFFC) Then
                    addtriangle(local2, (local6 + $05), (local6 + $04), local6)
                    addtriangle(local2, (local6 + $01), (local6 + $05), local6)
                    addtriangle(local2, (local6 + $02), (local6 + $06), (local6 + $07))
                    addtriangle(local2, (local6 + $02), (local6 + $07), (local6 + $03))
                EndIf
                local12 = local16
                local15 = local18
                local13 = local17
                local5 = (local5 + $03)
                local6 = (local6 + $04)
            EndIf
            local11 = (local11 + 0.01)
        Until (1.0 <= local11)
    Next
    local47 = (First bezier)
    local48 = (Last bezier)
    local19 = (local47\px[$00] - local48\px[$01])
    local20 = (local47\py[$00] - local48\py[$01])
    local21 = (local47\pz[$00] - local48\pz[$01])
    local22 = sqr((((local19 * local19) + (local20 * local20)) + (local21 * local21)))
    If (10.0 > local22) Then
        addtriangle(local0, $00, ((local5 + $01) - $03), (local5 - $03))
        addtriangle(local0, $00, $01, ((local5 + $01) - $03))
        addtriangle(local0, $01, ((local5 + $02) - $03), ((local5 + $01) - $03))
        addtriangle(local0, $01, $02, ((local5 + $02) - $03))
        local6 = (countvertices(local2) - $01)
        addtriangle(local2, $01, $00, (local6 - $03))
        addtriangle(local2, (local6 - $02), $01, (local6 - $03))
        addtriangle(local2, (local6 - $01), $02, $03)
        addtriangle(local2, (local6 - $01), $03, local6)
    EndIf
    freeentity(local8)
    freeentity(local9)
    updatenormals(track)
    updatenormals(trackwall)
    If (tracklighttype > $FFFFFFFF) Then
        updatenormals(tracklights)
    EndIf
    trackcopy = copymesh(track, track)
    flipmesh(trackcopy)
    trackwallcopy = copymesh(trackwall, trackwall)
    flipmesh(trackwallcopy)
    entitytype(track, $01, $00)
    entitytype(trackwall, $03, $00)
    local49 = 14.0
    local50 = createcylinder($03, $01, $00)
    positionmesh(local50, 0.0, 1.0, 0.0)
    scalemesh(local50, 0.1, (local49 / 2.0), 0.1)
    positionentity(local50, vertexx(local0, $00), vertexy(local0, $00), vertexz(local0, $00), $00)
    aligntovector(local50, vertexnx(local0, $00), vertexny(local0, $00), vertexnz(local0, $00), $02, 1.0)
    entityparent(local50, track, $01)
    local51 = createcylinder($03, $01, $00)
    positionmesh(local51, 0.0, 1.0, 0.0)
    scalemesh(local51, 0.1, (local49 / 2.0), 0.1)
    positionentity(local51, vertexx(local0, $02), vertexy(local0, $02), vertexz(local0, $02), $00)
    aligntovector(local51, vertexnx(local0, $02), vertexny(local0, $02), vertexnz(local0, $02), $02, 1.0)
    entityparent(local51, track, $01)
    local52 = 3.0
    local53 = createmesh($00)
    local0 = createsurface(local53, trackfinishflag)
    tformpoint(0.0, (local49 - local52), 0.0, local50, $00)
    local54 = addvertex(local0, tformedx(), tformedy(), tformedz(), 0.0, 1.0, 1.0)
    tformpoint(0.0, local49, 0.0, local50, $00)
    addvertex(local0, tformedx(), tformedy(), tformedz(), 0.0, 0.0, 1.0)
    tformpoint(0.0, (local49 - local52), 0.0, local51, $00)
    addvertex(local0, tformedx(), tformedy(), tformedz(), 6.0, 1.0, 1.0)
    tformpoint(0.0, local49, 0.0, local51, $00)
    addvertex(local0, tformedx(), tformedy(), tformedz(), 6.0, 0.0, 1.0)
    addtriangle(local0, local54, (local54 + $01), (local54 + $02))
    addtriangle(local0, (local54 + $01), (local54 + $03), (local54 + $02))
    addtriangle(local0, (local54 + $02), (local54 + $01), local54)
    addtriangle(local0, (local54 + $02), (local54 + $03), (local54 + $01))
    entityparent(local53, track, $01)
    updatenormals(local53)
    For local28 = Each trackpiece
        local55 = (After local28)
        If (local55 = Null) Then
            local55 = (First trackpiece)
        EndIf
        local28\Field7 = (local55\Field6 - local28\Field6)
    Next
    If (tracklighttype > $FFFFFFFF) Then
        entityfx(track, $03)
        entityfx(trackwall, $07)
        entityfx(tracklights, $03)
        lightentity(track, $40, $40, $40)
        lightentity(trackwall, $40, $40, $40)
        lightentity(tracklights, $40, $40, $40)
    EndIf
    Return $00
End Function
