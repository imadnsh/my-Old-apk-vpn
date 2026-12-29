.class public abstract LRm;
.super Lu91;
.source "SourceFile"


# instance fields
.field public final a:Lkotlin/jvm/functions/Function1;


# direct methods
.method public constructor <init>(Lkotlin/jvm/functions/Function1;)V
    .locals 1

    const-string v0, "typedArrayWrapper"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LRm;->a:Lkotlin/jvm/functions/Function1;

    return-void
.end method


# virtual methods
.method public b()Z
    .locals 1

    instance-of v0, p0, Lah2;

    return v0
.end method

.method public final c()Lexpo/modules/kotlin/jni/ExpectedType;
    .locals 2

    new-instance v0, Lexpo/modules/kotlin/jni/ExpectedType;

    sget-object v1, LdH;->n:LdH;

    filled-new-array {v1}, [LdH;

    move-result-object v1

    invoke-direct {v0, v1}, Lexpo/modules/kotlin/jni/ExpectedType;-><init>([LdH;)V

    return-object v0
.end method

.method public final d(Ljava/lang/Object;Lhg;Z)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lexpo/modules/kotlin/jni/JavaScriptTypedArray;

    iget-object p2, p0, LRm;->a:Lkotlin/jvm/functions/Function1;

    invoke-interface {p2, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LYg2;

    return-object p1
.end method
