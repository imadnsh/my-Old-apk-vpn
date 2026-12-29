.class public final Lcom/adapty/ui/internal/text/StringWrapperKt;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000\u00a2\u0006\u0004\u0008\u0002\u0010\u0003\u001a?\u0010\r\u001a\u00020\t*\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00052\u0016\u0008\u0002\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0008\u0012\u0004\u0012\u00020\t\u0018\u00010\u00072\n\u0008\u0002\u0010\u000c\u001a\u0004\u0018\u00010\u000bH\u0002\u00a2\u0006\u0004\u0008\r\u0010\u000e\u001a\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0002\u00a2\u0006\u0004\u0008\u0012\u0010\u0013\u00a8\u0006\u0014"
    }
    d2 = {
        "Lcom/adapty/ui/internal/text/StringWrapper;",
        "",
        "toPlainString",
        "(Lcom/adapty/ui/internal/text/StringWrapper;)Ljava/lang/String;",
        "Lud;",
        "Lcom/adapty/ui/internal/text/StringWrapper$Single;",
        "processedItem",
        "Lkotlin/Function1;",
        "Lcom/adapty/ui/internal/store/Message;",
        "LTi2;",
        "dispatch",
        "Lcom/adapty/ui/internal/ui/NavigationEntry;",
        "screen",
        "append",
        "(Lud;Lcom/adapty/ui/internal/text/StringWrapper$Single;Lkotlin/jvm/functions/Function1;Lcom/adapty/ui/internal/ui/NavigationEntry;)V",
        "Lcom/adapty/ui/internal/text/ComposeTextAttrs;",
        "attrs",
        "LPX1;",
        "createSpanStyle",
        "(Lcom/adapty/ui/internal/text/ComposeTextAttrs;)LPX1;",
        "adapty-ui_release"
    }
    k = 0x2
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation


# direct methods
.method public static final synthetic access$append(Lud;Lcom/adapty/ui/internal/text/StringWrapper$Single;Lkotlin/jvm/functions/Function1;Lcom/adapty/ui/internal/ui/NavigationEntry;)V
    .locals 0

    invoke-static {p0, p1, p2, p3}, Lcom/adapty/ui/internal/text/StringWrapperKt;->append(Lud;Lcom/adapty/ui/internal/text/StringWrapper$Single;Lkotlin/jvm/functions/Function1;Lcom/adapty/ui/internal/ui/NavigationEntry;)V

    return-void
.end method

.method private static final append(Lud;Lcom/adapty/ui/internal/text/StringWrapper$Single;Lkotlin/jvm/functions/Function1;Lcom/adapty/ui/internal/ui/NavigationEntry;)V
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lud;",
            "Lcom/adapty/ui/internal/text/StringWrapper$Single;",
            "Lkotlin/jvm/functions/Function1;",
            "Lcom/adapty/ui/internal/ui/NavigationEntry;",
            ")V"
        }
    .end annotation

    invoke-virtual {p1}, Lcom/adapty/ui/internal/text/StringWrapper$Single;->getAttrs()Lcom/adapty/ui/internal/text/ComposeTextAttrs;

    move-result-object v0

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    invoke-static {v0}, Lcom/adapty/ui/internal/text/StringWrapperKt;->createSpanStyle(Lcom/adapty/ui/internal/text/ComposeTextAttrs;)LPX1;

    move-result-object v0

    goto :goto_0

    :cond_0
    move-object v0, v1

    :goto_0
    invoke-virtual {p1}, Lcom/adapty/ui/internal/text/StringWrapper$Single;->getActions()Ljava/util/List;

    move-result-object v2

    check-cast v2, Ljava/util/Collection;

    invoke-interface {v2}, Ljava/util/Collection;->isEmpty()Z

    move-result v2

    if-nez v2, :cond_1

    if-eqz p2, :cond_1

    if-eqz p3, :cond_1

    invoke-virtual {p1}, Lcom/adapty/ui/internal/text/StringWrapper$Single;->getActions()Ljava/util/List;

    move-result-object v2

    new-instance v3, LJO0;

    new-instance v4, Ll92;

    invoke-direct {v4, v0, v1, v1, v1}, Ll92;-><init>(LPX1;LPX1;LPX1;LPX1;)V

    new-instance v0, Lcom/adapty/ui/internal/text/StringWrapperKt$append$1;

    invoke-direct {v0, p2, v2, p3}, Lcom/adapty/ui/internal/text/StringWrapperKt$append$1;-><init>(Lkotlin/jvm/functions/Function1;Ljava/util/List;Lcom/adapty/ui/internal/ui/NavigationEntry;)V

    const-string p2, "action"

    invoke-direct {v3, p2, v4, v0}, LJO0;-><init>(Ljava/lang/String;Ll92;LMO0;)V

    invoke-virtual {p0, v3}, Lud;->d(LJO0;)I

    move-result p2

    :try_start_0
    invoke-virtual {p1}, Lcom/adapty/ui/internal/text/StringWrapper$Single;->getValue()Ljava/lang/String;

    move-result-object p1

    iget-object p3, p0, Lud;->a:Ljava/lang/StringBuilder;

    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-virtual {p0, p2}, Lud;->c(I)V

    return-void

    :catchall_0
    move-exception p1

    invoke-virtual {p0, p2}, Lud;->c(I)V

    throw p1

    :cond_1
    if-eqz v0, :cond_2

    new-instance p2, Ltd;

    iget-object p3, p0, Lud;->a:Ljava/lang/StringBuilder;

    invoke-virtual {p3}, Ljava/lang/StringBuilder;->length()I

    move-result p3

    const/4 v1, 0x0

    const/16 v2, 0xc

    invoke-direct {p2, v0, p3, v1, v2}, Ltd;-><init>(Lsd;III)V

    iget-object p3, p0, Lud;->b:Ljava/util/ArrayList;

    invoke-virtual {p3, p2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    iget-object v0, p0, Lud;->c:Ljava/util/ArrayList;

    invoke-virtual {v0, p2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    invoke-virtual {p3}, Ljava/util/ArrayList;->size()I

    move-result p2

    add-int/lit8 p2, p2, -0x1

    :try_start_1
    invoke-virtual {p1}, Lcom/adapty/ui/internal/text/StringWrapper$Single;->getValue()Ljava/lang/String;

    move-result-object p1

    iget-object p3, p0, Lud;->a:Ljava/lang/StringBuilder;

    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    invoke-virtual {p0, p2}, Lud;->c(I)V

    return-void

    :catchall_1
    move-exception p1

    invoke-virtual {p0, p2}, Lud;->c(I)V

    throw p1

    :cond_2
    invoke-virtual {p1}, Lcom/adapty/ui/internal/text/StringWrapper$Single;->getValue()Ljava/lang/String;

    move-result-object p1

    iget-object p0, p0, Lud;->a:Ljava/lang/StringBuilder;

    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    return-void
.end method

.method public static synthetic append$default(Lud;Lcom/adapty/ui/internal/text/StringWrapper$Single;Lkotlin/jvm/functions/Function1;Lcom/adapty/ui/internal/ui/NavigationEntry;ILjava/lang/Object;)V
    .locals 1

    and-int/lit8 p5, p4, 0x2

    const/4 v0, 0x0

    if-eqz p5, :cond_0

    move-object p2, v0

    :cond_0
    and-int/lit8 p4, p4, 0x4

    if-eqz p4, :cond_1

    move-object p3, v0

    :cond_1
    invoke-static {p0, p1, p2, p3}, Lcom/adapty/ui/internal/text/StringWrapperKt;->append(Lud;Lcom/adapty/ui/internal/text/StringWrapper$Single;Lkotlin/jvm/functions/Function1;Lcom/adapty/ui/internal/ui/NavigationEntry;)V

    return-void
.end method

.method private static final createSpanStyle(Lcom/adapty/ui/internal/text/ComposeTextAttrs;)LPX1;
    .locals 22

    invoke-virtual/range {p0 .. p0}, Lcom/adapty/ui/internal/text/ComposeTextAttrs;->getTextColor-QN2ZGVo()Lzz;

    move-result-object v0

    if-eqz v0, :cond_0

    iget-wide v0, v0, Lzz;->a:J

    :goto_0
    move-wide v3, v0

    goto :goto_1

    :cond_0
    sget-wide v0, Lzz;->g:J

    goto :goto_0

    :goto_1
    invoke-virtual/range {p0 .. p0}, Lcom/adapty/ui/internal/text/ComposeTextAttrs;->getFontSize()Ljava/lang/Float;

    move-result-object v0

    const-wide v1, 0x100000000L

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Ljava/lang/Float;->floatValue()F

    move-result v0

    invoke-static {v0, v1, v2}, LyB2;->Q(FJ)J

    move-result-wide v5

    goto :goto_2

    :cond_1
    sget-wide v5, LM92;->c:J

    :goto_2
    invoke-virtual/range {p0 .. p0}, Lcom/adapty/ui/internal/text/ComposeTextAttrs;->getFontFamily()LIb0;

    move-result-object v10

    invoke-virtual/range {p0 .. p0}, Lcom/adapty/ui/internal/text/ComposeTextAttrs;->getBackgroundColor-QN2ZGVo()Lzz;

    move-result-object v0

    if-eqz v0, :cond_2

    iget-wide v7, v0, Lzz;->a:J

    :goto_3
    move-wide/from16 v17, v7

    goto :goto_4

    :cond_2
    sget-wide v7, Lzz;->g:J

    goto :goto_3

    :goto_4
    invoke-virtual/range {p0 .. p0}, Lcom/adapty/ui/internal/text/ComposeTextAttrs;->getTextDecoration()Lv72;

    move-result-object v19

    invoke-virtual/range {p0 .. p0}, Lcom/adapty/ui/internal/text/ComposeTextAttrs;->getLetterSpacing()Ljava/lang/Float;

    move-result-object v0

    if-eqz v0, :cond_3

    invoke-virtual {v0}, Ljava/lang/Float;->floatValue()F

    move-result v0

    invoke-static {v0, v1, v2}, LyB2;->Q(FJ)J

    move-result-wide v0

    :goto_5
    move-wide v12, v0

    goto :goto_6

    :cond_3
    sget-wide v0, LM92;->c:J

    goto :goto_5

    :goto_6
    new-instance v2, LPX1;

    const/16 v20, 0x0

    const v21, 0xe75c

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v11, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    invoke-direct/range {v2 .. v21}, LPX1;-><init>(JJLoc0;Lhc0;Lic0;LIb0;Ljava/lang/String;JLUm;LE82;LJQ0;JLv72;LsS1;I)V

    return-object v2
.end method

.method public static final toPlainString(Lcom/adapty/ui/internal/text/StringWrapper;)Ljava/lang/String;
    .locals 2

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    instance-of v0, p0, Lcom/adapty/ui/internal/text/StringWrapper$Single;

    if-eqz v0, :cond_0

    check-cast p0, Lcom/adapty/ui/internal/text/StringWrapper$Single;

    invoke-virtual {p0}, Lcom/adapty/ui/internal/text/StringWrapper$Single;->getValue()Ljava/lang/String;

    move-result-object p0

    return-object p0

    :cond_0
    instance-of v0, p0, Lcom/adapty/ui/internal/text/StringWrapper$ComplexStr;

    if-eqz v0, :cond_1

    check-cast p0, Lcom/adapty/ui/internal/text/StringWrapper$ComplexStr;

    const/4 v0, 0x3

    const/4 v1, 0x0

    invoke-static {p0, v1, v1, v0, v1}, Lcom/adapty/ui/internal/text/StringWrapper$ComplexStr;->resolve$default(Lcom/adapty/ui/internal/text/StringWrapper$ComplexStr;Lkotlin/jvm/functions/Function1;Lcom/adapty/ui/internal/ui/NavigationEntry;ILjava/lang/Object;)Lcom/adapty/ui/internal/text/AnnotatedStr;

    move-result-object p0

    invoke-virtual {p0}, Lcom/adapty/ui/internal/text/AnnotatedStr;->getValue()Lwd;

    move-result-object p0

    iget-object p0, p0, Lwd;->b:Ljava/lang/String;

    return-object p0

    :cond_1
    new-instance p0, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p0
.end method
