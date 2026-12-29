.class public Le91;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lg91;
.implements LnS;
.implements LDs1;
.implements LsH;
.implements Lt41;
.implements LNm2;
.implements LGG;


# direct methods
.method public static final j(Lf91;)V
    .locals 9

    sget-object v0, LVD1;->A:Lg02;

    :cond_0
    sget-object v0, LVD1;->A:Lg02;

    invoke-virtual {v0}, Lg02;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LCn1;

    move-object v2, v1

    check-cast v2, LBn1;

    iget-object v3, v2, LBn1;->c:Ltn1;

    invoke-virtual {v3, p0}, Ltn1;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LTO0;

    if-nez v4, :cond_1

    goto :goto_3

    :cond_1
    iget-object v5, v4, LTO0;->a:Ljava/lang/Object;

    iget-object v4, v4, LTO0;->b:Ljava/lang/Object;

    iget-object v6, v3, Ltn1;->a:LHe2;

    const/4 v7, 0x0

    if-eqz p0, :cond_2

    invoke-virtual {p0}, Ljava/lang/Object;->hashCode()I

    move-result v8

    goto :goto_0

    :cond_2
    move v8, v7

    :goto_0
    invoke-virtual {v6, v8, v7, p0}, LHe2;->v(IILjava/lang/Object;)LHe2;

    move-result-object v7

    if-ne v6, v7, :cond_3

    goto :goto_1

    :cond_3
    if-nez v7, :cond_4

    sget-object v3, Ltn1;->c:Ltn1;

    goto :goto_1

    :cond_4
    new-instance v6, Ltn1;

    iget v3, v3, Ltn1;->b:I

    add-int/lit8 v3, v3, -0x1

    invoke-direct {v6, v7, v3}, Ltn1;-><init>(LHe2;I)V

    move-object v3, v6

    :goto_1
    sget-object v6, LU81;->e:LU81;

    if-eq v5, v6, :cond_5

    invoke-interface {v3, v5}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    invoke-static {v7}, Lbz0;->n(Ljava/lang/Object;)V

    check-cast v7, LTO0;

    new-instance v8, LTO0;

    iget-object v7, v7, LTO0;->a:Ljava/lang/Object;

    invoke-direct {v8, v7, v4}, LTO0;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v3, v5, v8}, Ltn1;->a(Ljava/lang/Object;LTO0;)Ltn1;

    move-result-object v3

    :cond_5
    if-eq v4, v6, :cond_6

    invoke-interface {v3, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    invoke-static {v7}, Lbz0;->n(Ljava/lang/Object;)V

    check-cast v7, LTO0;

    new-instance v8, LTO0;

    iget-object v7, v7, LTO0;->b:Ljava/lang/Object;

    invoke-direct {v8, v5, v7}, LTO0;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v3, v4, v8}, Ltn1;->a(Ljava/lang/Object;LTO0;)Ltn1;

    move-result-object v3

    :cond_6
    if-eq v5, v6, :cond_7

    iget-object v7, v2, LBn1;->a:Ljava/lang/Object;

    goto :goto_2

    :cond_7
    move-object v7, v4

    :goto_2
    if-eq v4, v6, :cond_8

    iget-object v5, v2, LBn1;->b:Ljava/lang/Object;

    :cond_8
    new-instance v2, LBn1;

    invoke-direct {v2, v7, v5, v3}, LBn1;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ltn1;)V

    :goto_3
    if-eq v1, v2, :cond_9

    invoke-virtual {v0, v1, v2}, Lg02;->i(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    :cond_9
    return-void
.end method


# virtual methods
.method public a(Lg11;)Z
    .locals 7

    const/4 v0, 0x0

    move-object v1, v0

    :goto_0
    const/4 v2, 0x0

    if-eqz p1, :cond_7

    instance-of v3, p1, LXp1;

    if-eqz v3, :cond_0

    check-cast p1, LXp1;

    invoke-interface {p1}, LXp1;->w()V

    goto :goto_3

    :cond_0
    invoke-virtual {p1}, Lg11;->getKindSet$ui()I

    move-result v3

    const/16 v4, 0x10

    and-int/2addr v3, v4

    if-eqz v3, :cond_6

    instance-of v3, p1, LLQ;

    if-eqz v3, :cond_6

    move-object v3, p1

    check-cast v3, LLQ;

    iget-object v3, v3, LLQ;->b:Lg11;

    :goto_1
    const/4 v5, 0x1

    if-eqz v3, :cond_5

    invoke-virtual {v3}, Lg11;->getKindSet$ui()I

    move-result v6

    and-int/2addr v6, v4

    if-eqz v6, :cond_4

    add-int/lit8 v2, v2, 0x1

    if-ne v2, v5, :cond_1

    move-object p1, v3

    goto :goto_2

    :cond_1
    if-nez v1, :cond_2

    new-instance v1, LX31;

    new-array v5, v4, [Lg11;

    invoke-direct {v1, v5}, LX31;-><init>([Ljava/lang/Object;)V

    :cond_2
    if-eqz p1, :cond_3

    invoke-virtual {v1, p1}, LX31;->b(Ljava/lang/Object;)V

    move-object p1, v0

    :cond_3
    invoke-virtual {v1, v3}, LX31;->b(Ljava/lang/Object;)V

    :cond_4
    :goto_2
    invoke-virtual {v3}, Lg11;->getChild$ui()Lg11;

    move-result-object v3

    goto :goto_1

    :cond_5
    if-ne v2, v5, :cond_6

    goto :goto_0

    :cond_6
    :goto_3
    invoke-static {v1}, LIK1;->M(LX31;)Lg11;

    move-result-object p1

    goto :goto_0

    :cond_7
    return v2
.end method

.method public b()V
    .locals 0

    return-void
.end method

.method public c()I
    .locals 1

    const/16 v0, 0x10

    return v0
.end method

.method public d(Landroid/media/MediaExtractor;Ljava/lang/Object;)V
    .locals 0

    check-cast p2, Landroid/os/ParcelFileDescriptor;

    invoke-virtual {p2}, Landroid/os/ParcelFileDescriptor;->getFileDescriptor()Ljava/io/FileDescriptor;

    move-result-object p2

    invoke-virtual {p1, p2}, Landroid/media/MediaExtractor;->setDataSource(Ljava/io/FileDescriptor;)V

    return-void
.end method

.method public e()V
    .locals 2

    const-string v0, "DIAGNOSTIC_PROFILE_IS_COMPRESSED"

    const-string v1, "ProfileInstaller"

    invoke-static {v1, v0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    return-void
.end method

.method public f(ILjava/lang/Object;)V
    .locals 3

    packed-switch p1, :pswitch_data_0

    :pswitch_0
    const-string v0, ""

    goto :goto_0

    :pswitch_1
    const-string v0, "RESULT_DELETE_SKIP_FILE_SUCCESS"

    goto :goto_0

    :pswitch_2
    const-string v0, "RESULT_INSTALL_SKIP_FILE_SUCCESS"

    goto :goto_0

    :pswitch_3
    const-string v0, "RESULT_PARSE_EXCEPTION"

    goto :goto_0

    :pswitch_4
    const-string v0, "RESULT_IO_EXCEPTION"

    goto :goto_0

    :pswitch_5
    const-string v0, "RESULT_BASELINE_PROFILE_NOT_FOUND"

    goto :goto_0

    :pswitch_6
    const-string v0, "RESULT_DESIRED_FORMAT_UNSUPPORTED"

    goto :goto_0

    :pswitch_7
    const-string v0, "RESULT_NOT_WRITABLE"

    goto :goto_0

    :pswitch_8
    const-string v0, "RESULT_UNSUPPORTED_ART_VERSION"

    goto :goto_0

    :pswitch_9
    const-string v0, "RESULT_ALREADY_INSTALLED"

    goto :goto_0

    :pswitch_a
    const-string v0, "RESULT_INSTALL_SUCCESS"

    :goto_0
    const/4 v1, 0x6

    const-string v2, "ProfileInstaller"

    if-eq p1, v1, :cond_0

    const/4 v1, 0x7

    if-eq p1, v1, :cond_0

    const/16 v1, 0x8

    if-eq p1, v1, :cond_0

    invoke-static {v2, v0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    return-void

    :cond_0
    check-cast p2, Ljava/lang/Throwable;

    invoke-static {v2, v0, p2}, Lio/sentry/android/core/S;->i(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_0
        :pswitch_2
        :pswitch_1
    .end packed-switch
.end method

.method public g(Landroidx/compose/ui/node/LayoutNode;JLkk0;IZ)V
    .locals 0

    invoke-virtual/range {p1 .. p6}, Landroidx/compose/ui/node/LayoutNode;->C(JLkk0;IZ)V

    return-void
.end method

.method public getEventName()Ljava/lang/String;
    .locals 1

    const-string v0, "topWillAppear"

    return-object v0
.end method

.method public h()Ljava/lang/String;
    .locals 1

    const-string v0, "onWillAppear"

    return-object v0
.end method

.method public i(Landroid/media/MediaMetadataRetriever;Ljava/lang/Object;)V
    .locals 0

    check-cast p2, Landroid/os/ParcelFileDescriptor;

    invoke-virtual {p2}, Landroid/os/ParcelFileDescriptor;->getFileDescriptor()Ljava/io/FileDescriptor;

    move-result-object p2

    invoke-virtual {p1, p2}, Landroid/media/MediaMetadataRetriever;->setDataSource(Ljava/io/FileDescriptor;)V

    return-void
.end method

.method public k(Landroidx/compose/ui/node/LayoutNode;)Z
    .locals 0

    const/4 p1, 0x1

    return p1
.end method

.method public l(Ljava/lang/CharSequence;)Z
    .locals 0

    instance-of p1, p1, LHq1;

    return p1
.end method
