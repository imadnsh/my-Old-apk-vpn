.class public final LFP;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LdO1;


# instance fields
.field public final a:Lkotlin/jvm/functions/Function1;

.field public final b:LEP;

.field public final c:Lg41;

.field public final d:LOl1;

.field public final e:LOl1;

.field public final f:LOl1;


# direct methods
.method public constructor <init>(Lkotlin/jvm/functions/Function1;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LFP;->a:Lkotlin/jvm/functions/Function1;

    new-instance p1, LEP;

    invoke-direct {p1, p0}, LEP;-><init>(LFP;)V

    iput-object p1, p0, LFP;->b:LEP;

    new-instance p1, Lg41;

    invoke-direct {p1}, Lg41;-><init>()V

    iput-object p1, p0, LFP;->c:Lg41;

    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-static {p1}, Lje0;->I(Ljava/lang/Object;)LOl1;

    move-result-object v0

    iput-object v0, p0, LFP;->d:LOl1;

    invoke-static {p1}, Lje0;->I(Ljava/lang/Object;)LOl1;

    move-result-object v0

    iput-object v0, p0, LFP;->e:LOl1;

    invoke-static {p1}, Lje0;->I(Ljava/lang/Object;)LOl1;

    move-result-object p1

    iput-object p1, p0, LFP;->f:LOl1;

    return-void
.end method


# virtual methods
.method public final a()Z
    .locals 1

    iget-object v0, p0, LFP;->d:LOl1;

    invoke-virtual {v0}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    return v0
.end method

.method public final b(LZ31;Lkotlin/jvm/functions/Function2;LAF;)Ljava/lang/Object;
    .locals 2

    new-instance v0, LDP;

    const/4 v1, 0x0

    invoke-direct {v0, p0, p1, p2, v1}, LDP;-><init>(LFP;LZ31;Lkotlin/jvm/functions/Function2;LyF;)V

    invoke-static {v0, p3}, LZI;->m(Lkotlin/jvm/functions/Function2;LyF;)Ljava/lang/Object;

    move-result-object p1

    sget-object p2, LTG;->a:LTG;

    if-ne p1, p2, :cond_0

    return-object p1

    :cond_0
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

.method public final e(F)F
    .locals 1

    iget-object v0, p0, LFP;->a:Lkotlin/jvm/functions/Function1;

    invoke-static {p1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object p1

    invoke-interface {v0, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Number;

    invoke-virtual {p1}, Ljava/lang/Number;->floatValue()F

    move-result p1

    return p1
.end method
