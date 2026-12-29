.class public final LPd2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LpQ1;


# instance fields
.field public final a:LpQ1;

.field public final b:Lkotlin/jvm/functions/Function1;


# direct methods
.method public constructor <init>(LpQ1;Lkotlin/jvm/functions/Function1;)V
    .locals 1

    const-string v0, "sequence"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "transformer"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LPd2;->a:LpQ1;

    iput-object p2, p0, LPd2;->b:Lkotlin/jvm/functions/Function1;

    return-void
.end method


# virtual methods
.method public final iterator()Ljava/util/Iterator;
    .locals 1

    new-instance v0, LOd2;

    invoke-direct {v0, p0}, LOd2;-><init>(LPd2;)V

    return-object v0
.end method
