.class public final LU70;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LpQ1;


# instance fields
.field public final a:LpQ1;

.field public final b:Z

.field public final c:Lkotlin/jvm/functions/Function1;


# direct methods
.method public constructor <init>(LpQ1;ZLkotlin/jvm/functions/Function1;)V
    .locals 1

    const-string v0, "predicate"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LU70;->a:LpQ1;

    iput-boolean p2, p0, LU70;->b:Z

    iput-object p3, p0, LU70;->c:Lkotlin/jvm/functions/Function1;

    return-void
.end method


# virtual methods
.method public final iterator()Ljava/util/Iterator;
    .locals 1

    new-instance v0, LMX;

    invoke-direct {v0, p0}, LMX;-><init>(LU70;)V

    return-object v0
.end method
