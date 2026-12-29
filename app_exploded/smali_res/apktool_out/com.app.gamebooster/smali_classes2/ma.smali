.class public final Lma;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lte0;


# instance fields
.field public final synthetic i:I

.field public final synthetic j:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 3
    iput p2, p0, Lma;->i:I

    iput-object p1, p0, Lma;->j:Ljava/lang/Object;

    const/4 p1, 0x0

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method

.method public constructor <init>(Lte0;I)V
    .locals 0

    iput p2, p0, Lma;->i:I

    packed-switch p2, :pswitch_data_0

    .line 1
    check-cast p1, Lbf0;

    iput-object p1, p0, Lma;->j:Ljava/lang/Object;

    const/4 p1, 0x0

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void

    .line 2
    :pswitch_0
    check-cast p1, LEI0;

    iput-object p1, p0, Lma;->j:Ljava/lang/Object;

    const/4 p1, 0x0

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x16
        :pswitch_0
    .end packed-switch
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 17

    move-object/from16 v1, p0

    iget v0, v1, Lma;->i:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, v1, Lma;->j:Ljava/lang/Object;

    check-cast v0, Landroidx/compose/ui/graphics/vector/VectorPainter;

    sget-object v2, LTi2;->a:LTi2;

    iget-object v0, v0, Landroidx/compose/ui/graphics/vector/VectorPainter;->h:LOl1;

    invoke-virtual {v0, v2}, LOl1;->setValue(Ljava/lang/Object;)V

    return-object v2

    :pswitch_0
    new-instance v0, Landroid/view/inputmethod/BaseInputConnection;

    iget-object v2, v1, Lma;->j:Ljava/lang/Object;

    check-cast v2, LQ82;

    iget-object v2, v2, LQ82;->a:Landroid/view/View;

    const/4 v3, 0x0

    invoke-direct {v0, v2, v3}, Landroid/view/inputmethod/BaseInputConnection;-><init>(Landroid/view/View;Z)V

    return-object v0

    :pswitch_1
    iget-object v0, v1, Lma;->j:Ljava/lang/Object;

    check-cast v0, LY12;

    invoke-virtual {v0}, LY12;->a()LHJ0;

    move-result-object v0

    iget-object v2, v0, LHJ0;->a:Landroidx/compose/ui/node/LayoutNode;

    invoke-virtual {v2}, Landroidx/compose/ui/node/LayoutNode;->o()Ljava/util/List;

    move-result-object v3

    check-cast v3, LC31;

    iget-object v3, v3, LC31;->b:Ljava/lang/Object;

    check-cast v3, LX31;

    iget v3, v3, LX31;->c:I

    iget v4, v0, LHJ0;->n:I

    if-eq v4, v3, :cond_5

    iget-object v0, v0, LHJ0;->f:LO31;

    iget-object v3, v0, LO31;->c:[Ljava/lang/Object;

    iget-object v0, v0, LO31;->a:[J

    array-length v4, v0

    add-int/lit8 v4, v4, -0x2

    const/4 v5, 0x7

    const/4 v6, 0x0

    if-ltz v4, :cond_3

    move v7, v6

    :goto_0
    aget-wide v8, v0, v7

    not-long v10, v8

    shl-long/2addr v10, v5

    and-long/2addr v10, v8

    const-wide v12, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    and-long/2addr v10, v12

    cmp-long v10, v10, v12

    if-eqz v10, :cond_2

    sub-int v10, v7, v4

    not-int v10, v10

    ushr-int/lit8 v10, v10, 0x1f

    const/16 v11, 0x8

    rsub-int/lit8 v10, v10, 0x8

    move v12, v6

    :goto_1
    if-ge v12, v10, :cond_1

    const-wide/16 v13, 0xff

    and-long/2addr v13, v8

    const-wide/16 v15, 0x80

    cmp-long v13, v13, v15

    if-gez v13, :cond_0

    shl-int/lit8 v13, v7, 0x3

    add-int/2addr v13, v12

    aget-object v13, v3, v13

    check-cast v13, LAJ0;

    const/4 v14, 0x1

    iput-boolean v14, v13, LAJ0;->d:Z

    :cond_0
    shr-long/2addr v8, v11

    add-int/lit8 v12, v12, 0x1

    goto :goto_1

    :cond_1
    if-ne v10, v11, :cond_3

    :cond_2
    if-eq v7, v4, :cond_3

    add-int/lit8 v7, v7, 0x1

    goto :goto_0

    :cond_3
    iget-object v0, v2, Landroidx/compose/ui/node/LayoutNode;->i:Landroidx/compose/ui/node/LayoutNode;

    if-eqz v0, :cond_4

    iget-object v0, v2, Landroidx/compose/ui/node/LayoutNode;->H:LyJ0;

    iget-boolean v0, v0, LyJ0;->e:Z

    if-nez v0, :cond_5

    invoke-static {v2, v6, v5}, Landroidx/compose/ui/node/LayoutNode;->W(Landroidx/compose/ui/node/LayoutNode;ZI)V

    goto :goto_2

    :cond_4
    invoke-virtual {v2}, Landroidx/compose/ui/node/LayoutNode;->r()Z

    move-result v0

    if-nez v0, :cond_5

    invoke-static {v2, v6, v5}, Landroidx/compose/ui/node/LayoutNode;->Y(Landroidx/compose/ui/node/LayoutNode;ZI)V

    :cond_5
    :goto_2
    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    :pswitch_2
    iget-object v0, v1, Lma;->j:Ljava/lang/Object;

    check-cast v0, LhJ1;

    iget-object v0, v0, LhJ1;->a:Ljava/lang/Object;

    check-cast v0, Lcom/app/gamebooster/MainActivity;

    const v2, 0x7f0d0533

    const/4 v3, 0x0

    invoke-static {v0, v2, v3}, Landroid/view/View;->inflate(Landroid/content/Context;ILandroid/view/ViewGroup;)Landroid/view/View;

    move-result-object v0

    const-string v2, "null cannot be cast to non-null type android.view.ViewGroup"

    invoke-static {v0, v2}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, Landroid/view/ViewGroup;

    return-object v0

    :pswitch_3
    iget-object v0, v1, Lma;->j:Ljava/lang/Object;

    check-cast v0, LbW1;

    iget-object v0, v0, LbW1;->j:LOl1;

    invoke-virtual {v0}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    :pswitch_4
    iget-object v0, v1, Lma;->j:Ljava/lang/Object;

    check-cast v0, LG;

    invoke-virtual {v0}, LG;->i()Ljava/lang/String;

    move-result-object v2

    iget-object v0, v0, LG;->b:Ljava/lang/Object;

    check-cast v0, LuJ1;

    invoke-virtual {v0, v2}, LuJ1;->compileStatement(Ljava/lang/String;)LA32;

    move-result-object v0

    return-object v0

    :pswitch_5
    iget-object v0, v1, Lma;->j:Ljava/lang/Object;

    check-cast v0, LkE1;

    const/4 v2, 0x0

    iput-object v2, v0, LkE1;->g:Lj;

    const-string v2, "OnPositionedDispatch"

    invoke-static {v2}, Landroid/os/Trace;->beginSection(Ljava/lang/String;)V

    :try_start_0
    invoke-virtual {v0}, LkE1;->a()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-static {}, Landroid/os/Trace;->endSection()V

    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    :catchall_0
    move-exception v0

    invoke-static {}, Landroid/os/Trace;->endSection()V

    throw v0

    :pswitch_6
    iget-object v0, v1, Lma;->j:Ljava/lang/Object;

    check-cast v0, LEI0;

    invoke-interface {v0}, Lte0;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/io/File;

    const-string v2, "<this>"

    invoke-static {v0, v2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v0}, Ljava/io/File;->getName()Ljava/lang/String;

    move-result-object v2

    const-string v3, "getName(...)"

    invoke-static {v2, v3}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const/16 v3, 0x2e

    const-string v4, ""

    invoke-static {v3, v2, v4}, Lx12;->d1(CLjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    const-string v3, "preferences_pb"

    invoke-virtual {v2, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_6

    invoke-virtual {v0}, Ljava/io/File;->getAbsoluteFile()Ljava/io/File;

    move-result-object v0

    const-string v2, "file.absoluteFile"

    invoke-static {v0, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    return-object v0

    :cond_6
    const-string v2, "File extension for file: "

    const-string v3, " does not match required extension for Preferences file: preferences_pb"

    invoke-static {v0, v2, v3}, LMm1;->o(Ljava/io/File;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    new-instance v2, Ljava/lang/IllegalStateException;

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {v2, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v2

    :pswitch_7
    iget-object v0, v1, Lma;->j:Ljava/lang/Object;

    check-cast v0, Lxq1;

    invoke-static {v0}, Lxq1;->d(Lxq1;)LYI0;

    move-result-object v2

    const/4 v3, 0x0

    if-eqz v2, :cond_7

    invoke-interface {v2}, LYI0;->k()Z

    move-result v4

    if-eqz v4, :cond_7

    goto :goto_3

    :cond_7
    move-object v2, v3

    :goto_3
    if-eqz v2, :cond_8

    invoke-virtual {v0}, Lxq1;->getPopupContentSize-bOM6tXw()LGx0;

    move-result-object v0

    if-eqz v0, :cond_8

    const/4 v0, 0x1

    goto :goto_4

    :cond_8
    const/4 v0, 0x0

    :goto_4
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    return-object v0

    :pswitch_8
    iget-object v0, v1, Lma;->j:Ljava/lang/Object;

    check-cast v0, Lz71;

    invoke-virtual {v0}, Lz71;->r0()LSG;

    move-result-object v0

    return-object v0

    :pswitch_9
    iget-object v0, v1, Lma;->j:Ljava/lang/Object;

    check-cast v0, Lv71;

    iget-object v0, v0, Lv71;->d:LSG;

    return-object v0

    :pswitch_a
    iget-object v0, v1, Lma;->j:Ljava/lang/Object;

    check-cast v0, LcO0;

    iget-object v0, v0, LcO0;->a:Lty2;

    iget-object v0, v0, Lty2;->a:Ljava/lang/Object;

    check-cast v0, LsV0;

    iget-boolean v2, v0, LsV0;->b:Z

    if-eqz v2, :cond_9

    goto :goto_5

    :cond_9
    iget-boolean v2, v0, LsV0;->c:Z

    if-eqz v2, :cond_a

    const-string v2, "ManagedValuesStore tried to enter composition twice. Did you attempt to install the same store multiple times or into two compositions?"

    invoke-static {v2}, LJq1;->a(Ljava/lang/String;)V

    :cond_a
    invoke-virtual {v0}, LsV0;->c()V

    const/4 v2, 0x1

    iput-boolean v2, v0, LsV0;->c:Z

    :goto_5
    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    :pswitch_b
    iget-object v0, v1, Lma;->j:Ljava/lang/Object;

    check-cast v0, LAJ0;

    iget-object v2, v0, LAJ0;->g:LOl1;

    invoke-virtual {v2}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v2

    if-nez v2, :cond_b

    iget-object v0, v0, LAJ0;->c:LLC;

    if-eqz v0, :cond_b

    invoke-virtual {v0}, LLC;->l()V

    :cond_b
    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    :pswitch_c
    iget-object v0, v1, Lma;->j:Ljava/lang/Object;

    check-cast v0, Landroidx/compose/ui/node/LayoutNode;

    iget-object v0, v0, Landroidx/compose/ui/node/LayoutNode;->H:LyJ0;

    iget-object v2, v0, LyJ0;->p:LmX0;

    const/4 v3, 0x1

    iput-boolean v3, v2, LmX0;->y:Z

    iget-object v0, v0, LyJ0;->q:LeU0;

    if-eqz v0, :cond_c

    iput-boolean v3, v0, LeU0;->s:Z

    :cond_c
    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    :pswitch_d
    iget-object v0, v1, Lma;->j:Ljava/lang/Object;

    move-object v5, v0

    check-cast v5, LWx0;

    invoke-static {}, Ljava/lang/System;->nanoTime()J

    move-result-wide v6

    new-instance v3, LXE1;

    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    new-instance v4, LXE1;

    invoke-direct {v4}, Ljava/lang/Object;-><init>()V

    iget-object v2, v5, LWx0;->c:Ljava/lang/Object;

    monitor-enter v2

    :try_start_1
    iget-wide v8, v5, LWx0;->e:J

    sub-long v8, v6, v8

    iput-wide v8, v3, LXE1;->a:J

    iget v0, v5, LWx0;->d:I

    int-to-long v8, v0

    const-wide/32 v10, 0x3b9aca00

    div-long/2addr v10, v8

    iput-wide v10, v4, LXE1;->a:J
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    monitor-exit v2

    iget-object v0, v5, LWx0;->a:LSG;

    new-instance v2, LUx0;

    const/4 v8, 0x0

    invoke-direct/range {v2 .. v8}, LUx0;-><init>(LXE1;LXE1;LWx0;JLyF;)V

    const/4 v3, 0x3

    const/4 v4, 0x0

    invoke-static {v0, v4, v4, v2, v3}, Lth0;->G(LSG;LHG;LVG;Lkotlin/jvm/functions/Function2;I)LzZ1;

    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    :catchall_1
    move-exception v0

    monitor-exit v2

    throw v0

    :pswitch_e
    iget-object v0, v1, Lma;->j:Ljava/lang/Object;

    check-cast v0, LjU;

    iget-object v0, v0, LjU;->b:Ljava/lang/Object;

    check-cast v0, Landroid/view/View;

    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v0

    const-string v2, "input_method"

    invoke-virtual {v0, v2}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    const-string v2, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager"

    invoke-static {v0, v2}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, Landroid/view/inputmethod/InputMethodManager;

    return-object v0

    :pswitch_f
    iget-object v0, v1, Lma;->j:Ljava/lang/Object;

    check-cast v0, Lcq0;

    invoke-virtual {v0}, Lcq0;->b()I

    move-result v2

    new-array v3, v2, [B

    const/4 v4, 0x0

    :goto_6
    if-ge v4, v2, :cond_d

    iget-object v5, v0, Lcq0;->a:[B

    array-length v6, v5

    rem-int v6, v4, v6

    aget-byte v5, v5, v6

    aput-byte v5, v3, v4

    add-int/lit8 v4, v4, 0x1

    goto :goto_6

    :cond_d
    return-object v3

    :pswitch_10
    iget-object v0, v1, Lma;->j:Ljava/lang/Object;

    check-cast v0, Lbf0;

    invoke-interface {v0}, Lte0;->invoke()Ljava/lang/Object;

    move-result-object v0

    return-object v0

    :pswitch_11
    iget-object v0, v1, Lma;->j:Ljava/lang/Object;

    check-cast v0, LVg0;

    sget-object v2, LVg0;->d:LOg0;

    monitor-enter v2

    :try_start_2
    sget-object v3, LVg0;->f:LTJ;

    if-nez v3, :cond_e

    iget-object v0, v0, LVg0;->a:Landroid/content/Context;

    sget-object v3, LVg0;->e:LXq1;

    sget-object v4, LOg0;->a:[LqF0;

    const/4 v5, 0x0

    aget-object v4, v4, v5

    invoke-virtual {v3, v0, v4}, LXq1;->getValue(Ljava/lang/Object;LqF0;)Ljava/lang/Object;

    move-result-object v0

    move-object v3, v0

    check-cast v3, LTJ;

    sput-object v3, LVg0;->f:LTJ;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    goto :goto_7

    :catchall_2
    move-exception v0

    goto :goto_8

    :cond_e
    :goto_7
    monitor-exit v2

    return-object v3

    :goto_8
    monitor-exit v2

    throw v0

    :pswitch_12
    iget-object v0, v1, Lma;->j:Ljava/lang/Object;

    check-cast v0, Lge0;

    iget-object v2, v0, Lge0;->b:Ljava/lang/String;

    if-eqz v2, :cond_f

    iget-boolean v3, v0, Lge0;->d:Z

    if-eqz v3, :cond_f

    new-instance v3, Ljava/io/File;

    iget-object v4, v0, Lge0;->a:Landroid/content/Context;

    const-string v5, "context"

    invoke-static {v4, v5}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v4}, Landroid/content/Context;->getNoBackupFilesDir()Ljava/io/File;

    move-result-object v4

    const-string v5, "context.noBackupFilesDir"

    invoke-static {v4, v5}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {v3, v4, v2}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    new-instance v6, Lfe0;

    iget-object v7, v0, Lge0;->a:Landroid/content/Context;

    invoke-virtual {v3}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object v8

    new-instance v9, LOw2;

    const/16 v2, 0x13

    invoke-direct {v9, v2}, LOw2;-><init>(I)V

    iget-object v10, v0, Lge0;->c:LCK0;

    iget-boolean v11, v0, Lge0;->e:Z

    invoke-direct/range {v6 .. v11}, Lfe0;-><init>(Landroid/content/Context;Ljava/lang/String;LOw2;LCK0;Z)V

    goto :goto_9

    :cond_f
    new-instance v7, Lfe0;

    iget-object v8, v0, Lge0;->a:Landroid/content/Context;

    iget-object v9, v0, Lge0;->b:Ljava/lang/String;

    new-instance v10, LOw2;

    const/16 v2, 0x13

    invoke-direct {v10, v2}, LOw2;-><init>(I)V

    iget-object v11, v0, Lge0;->c:LCK0;

    iget-boolean v12, v0, Lge0;->e:Z

    invoke-direct/range {v7 .. v12}, Lfe0;-><init>(Landroid/content/Context;Ljava/lang/String;LOw2;LCK0;Z)V

    move-object v6, v7

    :goto_9
    iget-boolean v0, v0, Lge0;->g:Z

    invoke-virtual {v6, v0}, Landroid/database/sqlite/SQLiteOpenHelper;->setWriteAheadLoggingEnabled(Z)V

    return-object v6

    :pswitch_13
    iget-object v0, v1, Lma;->j:Ljava/lang/Object;

    check-cast v0, Ljb0;

    invoke-virtual {v0}, Ljb0;->t0()LXa0;

    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    :pswitch_14
    sget-object v2, Lq70;->e:Ljava/lang/Object;

    iget-object v0, v1, Lma;->j:Ljava/lang/Object;

    check-cast v0, Ljava/io/File;

    monitor-enter v2

    :try_start_3
    sget-object v3, Lq70;->d:Ljava/util/LinkedHashSet;

    invoke-virtual {v0}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object v0

    invoke-interface {v3, v0}, Ljava/util/Set;->remove(Ljava/lang/Object;)Z
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_3

    monitor-exit v2

    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    :catchall_3
    move-exception v0

    monitor-exit v2

    throw v0

    :pswitch_15
    iget-object v0, v1, Lma;->j:Ljava/lang/Object;

    check-cast v0, LxM0;

    iget-object v0, v0, LxM0;->e:LzK0;

    iget-object v0, v0, LzK0;->b:LLl1;

    invoke-virtual {v0}, LLl1;->h()I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    return-object v0

    :pswitch_16
    iget-object v0, v1, Lma;->j:Ljava/lang/Object;

    check-cast v0, LV31;

    invoke-interface {v0}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v2

    xor-int/lit8 v2, v2, 0x1

    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v2

    invoke-interface {v0, v2}, LV31;->setValue(Ljava/lang/Object;)V

    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    :pswitch_17
    iget-object v0, v1, Lma;->j:Ljava/lang/Object;

    check-cast v0, LLy;

    invoke-virtual {v0}, Lg11;->getCoroutineScope()LSG;

    move-result-object v2

    new-instance v3, LEy;

    const/4 v4, 0x0

    invoke-direct {v3, v0, v4}, LEy;-><init>(LLy;LyF;)V

    const/4 v0, 0x3

    invoke-static {v2, v4, v4, v3, v0}, Lth0;->G(LSG;LHG;LVG;Lkotlin/jvm/functions/Function2;I)LzZ1;

    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    :pswitch_18
    iget-object v0, v1, Lma;->j:Ljava/lang/Object;

    check-cast v0, LiE1;

    return-object v0

    :pswitch_19
    iget-object v0, v1, Lma;->j:Ljava/lang/Object;

    check-cast v0, LVg;

    iget-object v0, v0, LVg;->i:LOl1;

    invoke-virtual {v0}, LOl1;->getValue()Ljava/lang/Object;

    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    :pswitch_1a
    iget-object v0, v1, Lma;->j:Ljava/lang/Object;

    check-cast v0, Lde2;

    invoke-virtual {v0}, Lde2;->c()Ljava/lang/Object;

    move-result-object v2

    sget-object v3, Ld10;->c:Ld10;

    if-ne v2, v3, :cond_10

    iget-object v0, v0, Lde2;->d:LOl1;

    invoke-virtual {v0}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v3, :cond_10

    const/4 v0, 0x1

    goto :goto_a

    :cond_10
    const/4 v0, 0x0

    :goto_a
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    return-object v0

    :pswitch_1b
    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    :pswitch_1c
    iget-object v0, v1, Lma;->j:Ljava/lang/Object;

    check-cast v0, Loa;

    iget-object v0, v0, Loa;->c:LSG;

    const/4 v2, 0x0

    invoke-static {v0, v2}, LZI;->k(LSG;Ljava/util/concurrent/CancellationException;)V

    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1c
        :pswitch_1b
        :pswitch_1a
        :pswitch_19
        :pswitch_18
        :pswitch_17
        :pswitch_16
        :pswitch_15
        :pswitch_14
        :pswitch_13
        :pswitch_12
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
