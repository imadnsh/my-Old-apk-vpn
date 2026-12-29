.class public final Lm02;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LBS1;


# instance fields
.field public final a:I

.field public final b:LDS1;

.field public final c:[[I

.field public final d:[LDS1;

.field public final e:Lk02;

.field public final f:Lk02;

.field public final g:Lk02;

.field public final h:Lk02;


# direct methods
.method public constructor <init>(Ll02;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iget v0, p1, Ll02;->a:I

    iput v0, p0, Lm02;->a:I

    iget-object v0, p1, Ll02;->b:LDS1;

    iput-object v0, p0, Lm02;->b:LDS1;

    iget-object v0, p1, Ll02;->c:[[I

    iput-object v0, p0, Lm02;->c:[[I

    iget-object v0, p1, Ll02;->d:[LDS1;

    iput-object v0, p0, Lm02;->d:[LDS1;

    iget-object v0, p1, Ll02;->e:Lk02;

    iput-object v0, p0, Lm02;->e:Lk02;

    iget-object v0, p1, Ll02;->f:Lk02;

    iput-object v0, p0, Lm02;->f:Lk02;

    iget-object v0, p1, Ll02;->g:Lk02;

    iput-object v0, p0, Lm02;->g:Lk02;

    iget-object p1, p1, Ll02;->h:Lk02;

    iput-object p1, p0, Lm02;->h:Lk02;

    return-void
.end method

.method public static e(Ll02;Landroid/content/Context;Landroid/content/res/XmlResourceParser;Landroid/util/AttributeSet;Landroid/content/res/Resources$Theme;)V
    .locals 11

    invoke-interface {p2}, Lorg/xmlpull/v1/XmlPullParser;->getDepth()I

    move-result v0

    const/4 v1, 0x1

    add-int/2addr v0, v1

    :cond_0
    :goto_0
    invoke-interface {p2}, Lorg/xmlpull/v1/XmlPullParser;->next()I

    move-result v2

    if-eq v2, v1, :cond_7

    invoke-interface {p2}, Lorg/xmlpull/v1/XmlPullParser;->getDepth()I

    move-result v3

    if-ge v3, v0, :cond_1

    const/4 v4, 0x3

    if-eq v2, v4, :cond_7

    :cond_1
    const/4 v4, 0x2

    if-ne v2, v4, :cond_0

    if-gt v3, v0, :cond_0

    invoke-interface {p2}, Lorg/xmlpull/v1/XmlPullParser;->getName()Ljava/lang/String;

    move-result-object v2

    const-string v3, "item"

    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_2

    goto :goto_0

    :cond_2
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v2

    sget-object v3, LRv1;->w:[I

    const/4 v4, 0x0

    if-nez p4, :cond_3

    invoke-virtual {v2, p3, v3}, Landroid/content/res/Resources;->obtainAttributes(Landroid/util/AttributeSet;[I)Landroid/content/res/TypedArray;

    move-result-object v2

    goto :goto_1

    :cond_3
    invoke-virtual {p4, p3, v3, v4, v4}, Landroid/content/res/Resources$Theme;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    move-result-object v2

    :goto_1
    invoke-virtual {v2, v4, v4}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v3

    invoke-virtual {v2, v1, v4}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v5

    invoke-static {p1, v3, v5}, LDS1;->e(Landroid/content/Context;II)LCS1;

    move-result-object v3

    invoke-virtual {v3}, LCS1;->a()LDS1;

    move-result-object v3

    invoke-virtual {v2}, Landroid/content/res/TypedArray;->recycle()V

    invoke-interface {p3}, Landroid/util/AttributeSet;->getAttributeCount()I

    move-result v2

    new-array v5, v2, [I

    move v6, v4

    move v7, v6

    :goto_2
    if-ge v6, v2, :cond_6

    invoke-interface {p3, v6}, Landroid/util/AttributeSet;->getAttributeNameResource(I)I

    move-result v8

    const v9, 0x7f0404d0

    if-eq v8, v9, :cond_5

    const v9, 0x7f0404db

    if-eq v8, v9, :cond_5

    add-int/lit8 v9, v7, 0x1

    invoke-interface {p3, v6, v4}, Landroid/util/AttributeSet;->getAttributeBooleanValue(IZ)Z

    move-result v10

    if-eqz v10, :cond_4

    goto :goto_3

    :cond_4
    neg-int v8, v8

    :goto_3
    aput v8, v5, v7

    move v7, v9

    :cond_5
    add-int/lit8 v6, v6, 0x1

    goto :goto_2

    :cond_6
    invoke-static {v5, v7}, Landroid/util/StateSet;->trimStateSet([II)[I

    move-result-object v2

    invoke-virtual {p0, v2, v3}, Ll02;->a([ILDS1;)V

    goto :goto_0

    :cond_7
    return-void
.end method

.method public static f(Landroid/content/Context;Landroid/content/res/TypedArray;I)Lm02;
    .locals 5

    const/4 v0, 0x0

    invoke-virtual {p1, p2, v0}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result p1

    const/4 p2, 0x0

    if-nez p1, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    invoke-virtual {v0, p1}, Landroid/content/res/Resources;->getResourceTypeName(I)Ljava/lang/String;

    move-result-object v0

    const-string v1, "xml"

    invoke-static {v0, v1}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1

    :goto_0
    return-object p2

    :cond_1
    new-instance v0, Ll02;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    invoke-virtual {v0}, Ll02;->b()V

    :try_start_0
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    invoke-virtual {v1, p1}, Landroid/content/res/Resources;->getXml(I)Landroid/content/res/XmlResourceParser;

    move-result-object p1
    :try_end_0
    .catch Lorg/xmlpull/v1/XmlPullParserException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Landroid/content/res/Resources$NotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    :try_start_1
    invoke-static {p1}, Landroid/util/Xml;->asAttributeSet(Lorg/xmlpull/v1/XmlPullParser;)Landroid/util/AttributeSet;

    move-result-object v1

    :goto_1
    invoke-interface {p1}, Lorg/xmlpull/v1/XmlPullParser;->next()I

    move-result v2

    const/4 v3, 0x2

    if-eq v2, v3, :cond_2

    const/4 v4, 0x1

    if-eq v2, v4, :cond_2

    goto :goto_1

    :cond_2
    if-ne v2, v3, :cond_4

    invoke-interface {p1}, Lorg/xmlpull/v1/XmlPullParser;->getName()Ljava/lang/String;

    move-result-object v2

    const-string v3, "selector"

    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_3

    invoke-virtual {p0}, Landroid/content/Context;->getTheme()Landroid/content/res/Resources$Theme;

    move-result-object v2

    invoke-static {v0, p0, p1, v1, v2}, Lm02;->e(Ll02;Landroid/content/Context;Landroid/content/res/XmlResourceParser;Landroid/util/AttributeSet;Landroid/content/res/Resources$Theme;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    goto :goto_2

    :catchall_0
    move-exception p0

    goto :goto_3

    :cond_3
    :goto_2
    :try_start_2
    invoke-interface {p1}, Landroid/content/res/XmlResourceParser;->close()V
    :try_end_2
    .catch Lorg/xmlpull/v1/XmlPullParserException; {:try_start_2 .. :try_end_2} :catch_0
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_0
    .catch Landroid/content/res/Resources$NotFoundException; {:try_start_2 .. :try_end_2} :catch_0

    goto :goto_5

    :cond_4
    :try_start_3
    new-instance p0, Lorg/xmlpull/v1/XmlPullParserException;

    const-string v1, "No start tag found"

    invoke-direct {p0, v1}, Lorg/xmlpull/v1/XmlPullParserException;-><init>(Ljava/lang/String;)V

    throw p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    :goto_3
    if-eqz p1, :cond_5

    :try_start_4
    invoke-interface {p1}, Landroid/content/res/XmlResourceParser;->close()V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    goto :goto_4

    :catchall_1
    move-exception p1

    :try_start_5
    invoke-virtual {p0, p1}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    :cond_5
    :goto_4
    throw p0
    :try_end_5
    .catch Lorg/xmlpull/v1/XmlPullParserException; {:try_start_5 .. :try_end_5} :catch_0
    .catch Ljava/io/IOException; {:try_start_5 .. :try_end_5} :catch_0
    .catch Landroid/content/res/Resources$NotFoundException; {:try_start_5 .. :try_end_5} :catch_0

    :catch_0
    invoke-virtual {v0}, Ll02;->b()V

    :goto_5
    iget p0, v0, Ll02;->a:I

    if-nez p0, :cond_6

    goto :goto_6

    :cond_6
    new-instance p2, Lm02;

    invoke-direct {p2, v0}, Lm02;-><init>(Ll02;)V

    :goto_6
    return-object p2
.end method


# virtual methods
.method public final a(F)LDS1;
    .locals 1

    invoke-virtual {p0}, Lm02;->g()LDS1;

    move-result-object v0

    invoke-virtual {v0, p1}, LDS1;->a(F)LDS1;

    move-result-object p1

    return-object p1
.end method

.method public final b([I)LDS1;
    .locals 6

    const/4 v0, 0x0

    move v1, v0

    :goto_0
    const/4 v2, -0x1

    iget v3, p0, Lm02;->a:I

    iget-object v4, p0, Lm02;->c:[[I

    if-ge v1, v3, :cond_1

    aget-object v5, v4, v1

    invoke-static {v5, p1}, Landroid/util/StateSet;->stateSetMatches([I[I)Z

    move-result v5

    if-eqz v5, :cond_0

    goto :goto_1

    :cond_0
    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_1
    move v1, v2

    :goto_1
    if-gez v1, :cond_4

    sget-object v1, Landroid/util/StateSet;->WILD_CARD:[I

    :goto_2
    if-ge v0, v3, :cond_3

    aget-object v5, v4, v0

    invoke-static {v5, v1}, Landroid/util/StateSet;->stateSetMatches([I[I)Z

    move-result v5

    if-eqz v5, :cond_2

    move v2, v0

    goto :goto_3

    :cond_2
    add-int/lit8 v0, v0, 0x1

    goto :goto_2

    :cond_3
    :goto_3
    move v1, v2

    :cond_4
    iget-object v0, p0, Lm02;->d:[LDS1;

    iget-object v2, p0, Lm02;->h:Lk02;

    iget-object v3, p0, Lm02;->g:Lk02;

    iget-object v4, p0, Lm02;->f:Lk02;

    iget-object v5, p0, Lm02;->e:Lk02;

    if-nez v5, :cond_5

    if-nez v4, :cond_5

    if-nez v3, :cond_5

    if-nez v2, :cond_5

    aget-object p1, v0, v1

    return-object p1

    :cond_5
    aget-object v0, v0, v1

    invoke-virtual {v0}, LDS1;->k()LCS1;

    move-result-object v0

    if-eqz v5, :cond_6

    invoke-virtual {v5, p1}, Lk02;->c([I)LCG;

    move-result-object v1

    iput-object v1, v0, LCS1;->e:LCG;

    :cond_6
    if-eqz v4, :cond_7

    invoke-virtual {v4, p1}, Lk02;->c([I)LCG;

    move-result-object v1

    iput-object v1, v0, LCS1;->f:LCG;

    :cond_7
    if-eqz v3, :cond_8

    invoke-virtual {v3, p1}, Lk02;->c([I)LCG;

    move-result-object v1

    iput-object v1, v0, LCS1;->h:LCG;

    :cond_8
    if-eqz v2, :cond_9

    invoke-virtual {v2, p1}, Lk02;->c([I)LCG;

    move-result-object p1

    iput-object p1, v0, LCS1;->g:LCG;

    :cond_9
    invoke-virtual {v0}, LCS1;->a()LDS1;

    move-result-object p1

    return-object p1
.end method

.method public final c()LDS1;
    .locals 1

    invoke-virtual {p0}, Lm02;->g()LDS1;

    move-result-object v0

    return-object v0
.end method

.method public final d(LoG1;)LDS1;
    .locals 1

    invoke-virtual {p0}, Lm02;->g()LDS1;

    move-result-object v0

    invoke-virtual {v0, p1}, LDS1;->d(LoG1;)LDS1;

    move-result-object p1

    return-object p1
.end method

.method public final g()LDS1;
    .locals 5

    iget-object v0, p0, Lm02;->b:LDS1;

    iget-object v1, p0, Lm02;->h:Lk02;

    iget-object v2, p0, Lm02;->g:Lk02;

    iget-object v3, p0, Lm02;->f:Lk02;

    iget-object v4, p0, Lm02;->e:Lk02;

    if-nez v4, :cond_0

    if-nez v3, :cond_0

    if-nez v2, :cond_0

    if-nez v1, :cond_0

    return-object v0

    :cond_0
    invoke-virtual {v0}, LDS1;->k()LCS1;

    move-result-object v0

    if-eqz v4, :cond_1

    iget-object v4, v4, Lk02;->b:LCG;

    iput-object v4, v0, LCS1;->e:LCG;

    :cond_1
    if-eqz v3, :cond_2

    iget-object v3, v3, Lk02;->b:LCG;

    iput-object v3, v0, LCS1;->f:LCG;

    :cond_2
    if-eqz v2, :cond_3

    iget-object v2, v2, Lk02;->b:LCG;

    iput-object v2, v0, LCS1;->h:LCG;

    :cond_3
    if-eqz v1, :cond_4

    iget-object v1, v1, Lk02;->b:LCG;

    iput-object v1, v0, LCS1;->g:LCG;

    :cond_4
    invoke-virtual {v0}, LCS1;->a()LDS1;

    move-result-object v0

    return-object v0
.end method

.method public final j()Z
    .locals 2

    iget v0, p0, Lm02;->a:I

    const/4 v1, 0x1

    if-gt v0, v1, :cond_4

    iget-object v0, p0, Lm02;->e:Lk02;

    if-eqz v0, :cond_0

    iget v0, v0, Lk02;->a:I

    if-le v0, v1, :cond_0

    goto :goto_0

    :cond_0
    iget-object v0, p0, Lm02;->f:Lk02;

    if-eqz v0, :cond_1

    iget v0, v0, Lk02;->a:I

    if-le v0, v1, :cond_1

    goto :goto_0

    :cond_1
    iget-object v0, p0, Lm02;->g:Lk02;

    if-eqz v0, :cond_2

    iget v0, v0, Lk02;->a:I

    if-le v0, v1, :cond_2

    goto :goto_0

    :cond_2
    iget-object v0, p0, Lm02;->h:Lk02;

    if-eqz v0, :cond_3

    iget v0, v0, Lk02;->a:I

    if-le v0, v1, :cond_3

    goto :goto_0

    :cond_3
    const/4 v0, 0x0

    return v0

    :cond_4
    :goto_0
    return v1
.end method
