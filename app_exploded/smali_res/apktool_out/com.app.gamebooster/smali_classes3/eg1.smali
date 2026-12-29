.class public final Leg1;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic i:LVf1;


# direct methods
.method public constructor <init>(LVf1;)V
    .locals 0

    iput-object p1, p0, Leg1;->i:LVf1;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    iget-object v0, p0, Leg1;->i:LVf1;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v1, Lcg1;

    const/4 v2, 0x0

    invoke-direct {v1, v0, p1, v2}, Lcg1;-><init>(LVf1;ZLyF;)V

    const/4 p1, 0x1

    invoke-static {v1, p1}, LLV1;->h0(Lkotlin/jvm/functions/Function1;Z)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
