.class public final Lcom/ironsource/M1;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Lcom/ironsource/M1;

.field private static final b:Ljava/lang/String; = "\"main\""

.field private static final c:Ljava/lang/String; = "at "

.field private static final d:Ljava/lang/String; = "|"

.field private static final e:Ljava/lang/String; = "- "

.field private static final f:Ljava/lang/String; = "\""

.field private static final g:Ljava/lang/String; = "Native method"

.field private static final h:I = 0x100

.field private static final i:I = 0x4e20

.field private static final j:I = -0x1


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lcom/ironsource/M1;

    invoke-direct {v0}, Lcom/ironsource/M1;-><init>()V

    sput-object v0, Lcom/ironsource/M1;->a:Lcom/ironsource/M1;

    return-void
.end method

.method private constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method private final a(Ljava/lang/String;)Ljava/lang/String;
    .locals 2

    .line 15
    const-string v0, "Native method"

    invoke-static {p1, v0}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 p1, 0x0

    return-object p1

    :cond_0
    const/16 v0, 0x3a

    .line 16
    invoke-static {p1, v0}, Lx12;->z0(Ljava/lang/CharSequence;C)Z

    move-result v1

    if-eqz v1, :cond_1

    .line 17
    invoke-static {v0, p1, p1}, Lx12;->h1(CLjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    :cond_1
    return-object p1
.end method

.method private final b(Ljava/lang/String;)I
    .locals 2

    const/16 v0, 0x3a

    .line 19
    invoke-static {p1, v0}, Lx12;->z0(Ljava/lang/CharSequence;C)Z

    move-result v1

    if-eqz v1, :cond_0

    .line 20
    invoke-static {v0, p1, p1}, Lx12;->d1(CLjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    .line 21
    invoke-static {p1}, LE12;->w0(Ljava/lang/String;)Ljava/lang/Integer;

    move-result-object p1

    if-eqz p1, :cond_0

    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result p1

    return p1

    :cond_0
    const/4 p1, -0x1

    return p1
.end method

.method private final b(Ljava/io/BufferedReader;)[Ljava/lang/StackTraceElement;
    .locals 5

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 2
    invoke-virtual {p1}, Ljava/io/BufferedReader;->readLine()Ljava/lang/String;

    move-result-object v1

    :goto_0
    const/4 v2, 0x0

    if-eqz v1, :cond_3

    .line 3
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v3

    const/16 v4, 0x100

    if-ge v3, v4, :cond_3

    .line 4
    invoke-static {v1}, Lx12;->n1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    .line 5
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    move-result v3

    if-nez v3, :cond_0

    .line 6
    new-array p1, v2, [Ljava/lang/StackTraceElement;

    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object p1

    check-cast p1, [Ljava/lang/StackTraceElement;

    return-object p1

    .line 7
    :cond_0
    const-string v3, "\""

    .line 8
    invoke-static {v1, v3, v2}, LE12;->v0(Ljava/lang/String;Ljava/lang/String;Z)Z

    move-result v3

    if-eqz v3, :cond_1

    .line 9
    new-array p1, v2, [Ljava/lang/StackTraceElement;

    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object p1

    check-cast p1, [Ljava/lang/StackTraceElement;

    return-object p1

    .line 10
    :cond_1
    const-string/jumbo v3, "|"

    .line 11
    invoke-static {v1, v3, v2}, LE12;->v0(Ljava/lang/String;Ljava/lang/String;Z)Z

    move-result v3

    if-nez v3, :cond_2

    .line 12
    const-string v3, "- "

    .line 13
    invoke-static {v1, v3, v2}, LE12;->v0(Ljava/lang/String;Ljava/lang/String;Z)Z

    move-result v3

    if-nez v3, :cond_2

    .line 14
    const-string v3, "at "

    .line 15
    invoke-static {v1, v3, v2}, LE12;->v0(Ljava/lang/String;Ljava/lang/String;Z)Z

    move-result v2

    if-eqz v2, :cond_2

    .line 16
    invoke-direct {p0, v1}, Lcom/ironsource/M1;->c(Ljava/lang/String;)Ljava/lang/StackTraceElement;

    move-result-object v1

    if-eqz v1, :cond_2

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 17
    :cond_2
    invoke-virtual {p1}, Ljava/io/BufferedReader;->readLine()Ljava/lang/String;

    move-result-object v1

    goto :goto_0

    .line 18
    :cond_3
    new-array p1, v2, [Ljava/lang/StackTraceElement;

    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object p1

    check-cast p1, [Ljava/lang/StackTraceElement;

    return-object p1
.end method

.method private final c(Ljava/lang/String;)Ljava/lang/StackTraceElement;
    .locals 7

    const/16 v0, 0x28

    const/4 v1, 0x0

    const/4 v2, 0x6

    invoke-static {p1, v0, v1, v2}, Lx12;->H0(Ljava/lang/CharSequence;CII)I

    move-result v0

    const/16 v3, 0x29

    invoke-static {p1, v3, v1, v2}, Lx12;->M0(Ljava/lang/CharSequence;CII)I

    move-result v3

    const/4 v4, 0x3

    if-le v0, v4, :cond_2

    if-ge v3, v0, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {p1, v4, v0}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v4

    const-string v5, "substring(...)"

    invoke-static {v4, v5}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v4}, Lx12;->n1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v4

    const/16 v6, 0x2e

    invoke-static {v4, v6, v1, v2}, Lx12;->M0(Ljava/lang/CharSequence;CII)I

    move-result v2

    if-lez v2, :cond_2

    invoke-virtual {v4}, Ljava/lang/String;->length()I

    move-result v6

    add-int/lit8 v6, v6, -0x1

    if-ne v2, v6, :cond_1

    goto :goto_0

    :cond_1
    invoke-virtual {v4, v1, v2}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v1

    invoke-static {v1, v5}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    add-int/lit8 v2, v2, 0x1

    invoke-virtual {v4, v2}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object v2

    invoke-static {v2, v5}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    add-int/lit8 v0, v0, 0x1

    invoke-virtual {p1, v0, v3}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object p1

    invoke-static {p1, v5}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, Ljava/lang/StackTraceElement;

    invoke-direct {p0, p1}, Lcom/ironsource/M1;->a(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-direct {p0, p1}, Lcom/ironsource/M1;->b(Ljava/lang/String;)I

    move-result p1

    invoke-direct {v0, v1, v2, v3, p1}, Ljava/lang/StackTraceElement;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V

    return-object v0

    :cond_2
    :goto_0
    const/4 p1, 0x0

    return-object p1
.end method


# virtual methods
.method public final a(Ljava/io/BufferedReader;)[Ljava/lang/StackTraceElement;
    .locals 6

    const-string v0, "reader"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    invoke-virtual {p1}, Ljava/io/BufferedReader;->readLine()Ljava/lang/String;

    move-result-object v0

    const/4 v1, 0x0

    move v2, v1

    :goto_0
    if-eqz v0, :cond_3

    add-int/lit8 v3, v2, 0x1

    const/16 v4, 0x4e20

    if-ge v2, v4, :cond_3

    .line 5
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v2

    move v4, v1

    :goto_1
    if-ge v4, v2, :cond_1

    .line 6
    invoke-virtual {v0, v4}, Ljava/lang/String;->charAt(I)C

    move-result v5

    .line 7
    invoke-static {v5}, Lbz0;->M(C)Z

    move-result v5

    if-nez v5, :cond_0

    .line 8
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v2

    invoke-virtual {v0, v4, v2}, Ljava/lang/String;->subSequence(II)Ljava/lang/CharSequence;

    move-result-object v0

    goto :goto_2

    :cond_0
    add-int/lit8 v4, v4, 0x1

    goto :goto_1

    .line 9
    :cond_1
    const-string v0, ""

    .line 10
    :goto_2
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    const-string v2, "\"main\""

    .line 11
    invoke-static {v0, v2, v1}, LE12;->v0(Ljava/lang/String;Ljava/lang/String;Z)Z

    move-result v0

    if-eqz v0, :cond_2

    .line 12
    invoke-direct {p0, p1}, Lcom/ironsource/M1;->b(Ljava/io/BufferedReader;)[Ljava/lang/StackTraceElement;

    move-result-object p1

    return-object p1

    .line 13
    :cond_2
    invoke-virtual {p1}, Ljava/io/BufferedReader;->readLine()Ljava/lang/String;

    move-result-object v0

    move v2, v3

    goto :goto_0

    .line 14
    :cond_3
    new-array p1, v1, [Ljava/lang/StackTraceElement;

    return-object p1
.end method

.method public final a(Ljava/io/InputStream;)[Ljava/lang/StackTraceElement;
    .locals 2

    const-string v0, "input"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    sget-object v0, Lfw;->a:Ljava/nio/charset/Charset;

    new-instance v1, Ljava/io/InputStreamReader;

    invoke-direct {v1, p1, v0}, Ljava/io/InputStreamReader;-><init>(Ljava/io/InputStream;Ljava/nio/charset/Charset;)V

    new-instance p1, Ljava/io/BufferedReader;

    const/16 v0, 0x2000

    invoke-direct {p1, v1, v0}, Ljava/io/BufferedReader;-><init>(Ljava/io/Reader;I)V

    :try_start_0
    sget-object v0, Lcom/ironsource/M1;->a:Lcom/ironsource/M1;

    invoke-virtual {v0, p1}, Lcom/ironsource/M1;->a(Ljava/io/BufferedReader;)[Ljava/lang/StackTraceElement;

    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 2
    invoke-interface {p1}, Ljava/io/Closeable;->close()V

    return-object v0

    :catchall_0
    move-exception v0

    .line 3
    :try_start_1
    throw v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    :catchall_1
    move-exception v1

    invoke-static {p1, v0}, LGa2;->q(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    throw v1
.end method
