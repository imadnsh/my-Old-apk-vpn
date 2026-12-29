.class public final LdD0;
.super LR81;
.source "SourceFile"


# instance fields
.field public final c:Ljava/lang/reflect/Constructor;


# direct methods
.method public constructor <init>(Ljava/lang/reflect/Constructor;)V
    .locals 1

    const-string v0, "constructor"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LdD0;->c:Ljava/lang/reflect/Constructor;

    return-void
.end method


# virtual methods
.method public final j()Ljava/lang/String;
    .locals 7

    iget-object v0, p0, LdD0;->c:Ljava/lang/reflect/Constructor;

    invoke-virtual {v0}, Ljava/lang/reflect/Constructor;->getParameterTypes()[Ljava/lang/Class;

    move-result-object v1

    const-string v0, "getParameterTypes(...)"

    invoke-static {v1, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v5, LC10;->j:LC10;

    const/16 v6, 0x18

    const-string v2, ""

    const-string v3, "<init>("

    const-string v4, ")V"

    invoke-static/range {v1 .. v6}, Lli;->F0([Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;I)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
