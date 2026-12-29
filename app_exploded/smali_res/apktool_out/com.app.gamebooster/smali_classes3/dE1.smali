.class public final LdE1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lep0;


# instance fields
.field public final a:LYn0;

.field public final b:LLq0;

.field public final c:LpD;


# direct methods
.method public constructor <init>(LYn0;LLq0;LpD;)V
    .locals 1

    const-string v0, "_operationRepo"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "_identityModelStore"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "_configModelStore"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LdE1;->a:LYn0;

    iput-object p2, p0, LdE1;->b:LLq0;

    iput-object p3, p0, LdE1;->c:LpD;

    return-void
.end method


# virtual methods
.method public final start()V
    .locals 2

    new-instance v0, LcE1;

    const/4 v1, 0x0

    invoke-direct {v0, p0, v1}, LcE1;-><init>(LdE1;LyF;)V

    const/4 v1, 0x1

    invoke-static {v0, v1}, LLV1;->h0(Lkotlin/jvm/functions/Function1;Z)V

    return-void
.end method
