.class public final LAT1;
.super Lu91;
.source "SourceFile"


# instance fields
.field public final a:LzF0;

.field public final b:LZr;

.field public final c:Lv42;


# direct methods
.method public constructor <init>(LzF0;)V
    .locals 1

    const-string v0, "type"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LAT1;->a:LzF0;

    new-instance p1, LZr;

    const/4 v0, 0x1

    invoke-direct {p1, v0}, LZr;-><init>(I)V

    iput-object p1, p0, LAT1;->b:LZr;

    new-instance p1, LKN1;

    const/4 v0, 0x4

    invoke-direct {p1, p0, v0}, LKN1;-><init>(Ljava/lang/Object;I)V

    invoke-static {p1}, Ls81;->U(Lte0;)Lv42;

    move-result-object p1

    iput-object p1, p0, LAT1;->c:Lv42;

    return-void
.end method


# virtual methods
.method public final b()Z
    .locals 1

    iget-object v0, p0, LAT1;->b:LZr;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 v0, 0x0

    return v0
.end method

.method public final c()Lexpo/modules/kotlin/jni/ExpectedType;
    .locals 1

    iget-object v0, p0, LAT1;->b:LZr;

    invoke-virtual {v0}, LZr;->c()Lexpo/modules/kotlin/jni/ExpectedType;

    move-result-object v0

    return-object v0
.end method

.method public final d(Ljava/lang/Object;Lhg;Z)Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, LAT1;->b:LZr;

    invoke-virtual {v0, p1, p2, p3}, LZr;->d(Ljava/lang/Object;Lhg;Z)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lexpo/modules/kotlin/sharedobjects/SharedRef;

    return-object p1
.end method
