.class public abstract LYs;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LHw0;

.field public static final b:LHw0;

.field public static final c:LHw0;

.field public static final d:LHw0;

.field public static final e:LHw0;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    sget-object v0, LHd;->e:LHd;

    sget v1, LEs;->a:I

    new-instance v1, LHw0;

    invoke-direct {v1, v0}, LHw0;-><init>(Lkotlin/jvm/functions/Function1;)V

    sput-object v1, LYs;->a:LHw0;

    sget-object v0, LHd;->f:LHd;

    new-instance v1, LHw0;

    invoke-direct {v1, v0}, LHw0;-><init>(Lkotlin/jvm/functions/Function1;)V

    sput-object v1, LYs;->b:LHw0;

    sget-object v0, LHd;->g:LHd;

    new-instance v1, LHw0;

    invoke-direct {v1, v0}, LHw0;-><init>(Lkotlin/jvm/functions/Function1;)V

    sput-object v1, LYs;->c:LHw0;

    sget-object v0, LHd;->h:LHd;

    new-instance v1, LHw0;

    invoke-direct {v1, v0}, LHw0;-><init>(Lkotlin/jvm/functions/Function1;)V

    sput-object v1, LYs;->d:LHw0;

    sget-object v0, LHd;->i:LHd;

    new-instance v1, LHw0;

    invoke-direct {v1, v0}, LHw0;-><init>(Lkotlin/jvm/functions/Function1;)V

    sput-object v1, LYs;->e:LHw0;

    return-void
.end method

.method public static final a(Ljava/lang/Class;)LfE0;
    .locals 1

    const-string v0, "jClass"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v0, LYs;->a:LHw0;

    invoke-virtual {v0, p0}, LHw0;->A(Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object p0

    const-string v0, "null cannot be cast to non-null type kotlin.reflect.jvm.internal.KClassImpl<T of kotlin.reflect.jvm.internal.CachesKt.getOrCreateKotlinClass>"

    invoke-static {p0, v0}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p0, LfE0;

    return-object p0
.end method
