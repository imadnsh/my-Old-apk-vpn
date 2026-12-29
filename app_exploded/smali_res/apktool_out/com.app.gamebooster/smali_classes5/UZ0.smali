.class public final LUZ0;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Lkotlin/jvm/functions/Function2;

.field public final b:LQA;

.field public final c:Lb02;

.field public final d:LHG;


# direct methods
.method public constructor <init>(Lkotlin/jvm/functions/Function2;LQA;Lb02;LHG;)V
    .locals 1

    const-string v0, "transform"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "callerContext"

    invoke-static {p4, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LUZ0;->a:Lkotlin/jvm/functions/Function2;

    iput-object p2, p0, LUZ0;->b:LQA;

    iput-object p3, p0, LUZ0;->c:Lb02;

    iput-object p4, p0, LUZ0;->d:LHG;

    return-void
.end method
