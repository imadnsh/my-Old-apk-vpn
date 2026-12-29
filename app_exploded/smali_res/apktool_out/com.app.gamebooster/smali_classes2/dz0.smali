.class public final Ldz0;
.super LAF;
.source "SourceFile"


# instance fields
.field public f:I

.field public final synthetic g:Lkotlin/jvm/functions/Function2;

.field public final synthetic h:LyF;


# direct methods
.method public constructor <init>(LyF;LHG;Lkotlin/jvm/functions/Function2;LyF;)V
    .locals 0

    iput-object p3, p0, Ldz0;->g:Lkotlin/jvm/functions/Function2;

    iput-object p4, p0, Ldz0;->h:LyF;

    invoke-direct {p0, p1, p2}, LAF;-><init>(LyF;LHG;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    iget v0, p0, Ldz0;->f:I

    const/4 v1, 0x2

    const/4 v2, 0x1

    if-eqz v0, :cond_1

    if-ne v0, v2, :cond_0

    iput v1, p0, Ldz0;->f:I

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    return-object p1

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "This coroutine had already completed"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    iput v2, p0, Ldz0;->f:I

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    const-string p1, "null cannot be cast to non-null type kotlin.Function2<R of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted, kotlin.coroutines.Continuation<T of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted>, kotlin.Any?>"

    iget-object v0, p0, Ldz0;->g:Lkotlin/jvm/functions/Function2;

    invoke-static {v0, p1}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v1, v0}, LCg2;->p(ILjava/lang/Object;)V

    iget-object p1, p0, Ldz0;->h:LyF;

    invoke-interface {v0, p1, p0}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
