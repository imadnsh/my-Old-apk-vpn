.class public final LHN1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LdO1;


# static fields
.field public static final j:LPH1;


# instance fields
.field public final a:LLl1;

.field public final b:LLl1;

.field public final c:LLl1;

.field public final d:Lt31;

.field public final e:LLl1;

.field public f:F

.field public final g:LFP;

.field public final h:LrR;

.field public final i:LrR;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, LML1;

    const/16 v1, 0x1c

    invoke-direct {v0, v1}, LML1;-><init>(I)V

    new-instance v1, LNL1;

    const/16 v2, 0xc

    invoke-direct {v1, v2}, LNL1;-><init>(I)V

    new-instance v2, LPH1;

    invoke-direct {v2, v0, v1}, LPH1;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    sput-object v2, LHN1;->j:LPH1;

    return-void
.end method

.method public constructor <init>(I)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, LLl1;

    invoke-direct {v0, p1}, LLl1;-><init>(I)V

    iput-object v0, p0, LHN1;->a:LLl1;

    new-instance p1, LLl1;

    const/4 v0, 0x0

    invoke-direct {p1, v0}, LLl1;-><init>(I)V

    iput-object p1, p0, LHN1;->b:LLl1;

    new-instance p1, LLl1;

    invoke-direct {p1, v0}, LLl1;-><init>(I)V

    iput-object p1, p0, LHN1;->c:LLl1;

    new-instance p1, Lt31;

    invoke-direct {p1}, Lt31;-><init>()V

    iput-object p1, p0, LHN1;->d:Lt31;

    new-instance p1, LLl1;

    const v0, 0x7fffffff

    invoke-direct {p1, v0}, LLl1;-><init>(I)V

    iput-object p1, p0, LHN1;->e:LLl1;

    new-instance p1, LjV0;

    const/16 v0, 0x18

    invoke-direct {p1, p0, v0}, LjV0;-><init>(Ljava/lang/Object;I)V

    new-instance v0, LFP;

    invoke-direct {v0, p1}, LFP;-><init>(Lkotlin/jvm/functions/Function1;)V

    iput-object v0, p0, LHN1;->g:LFP;

    new-instance p1, LGN1;

    const/4 v0, 0x0

    invoke-direct {p1, p0, v0}, LGN1;-><init>(LHN1;I)V

    invoke-static {p1}, Lje0;->t(Lte0;)LrR;

    move-result-object p1

    iput-object p1, p0, LHN1;->h:LrR;

    new-instance p1, LGN1;

    const/4 v0, 0x1

    invoke-direct {p1, p0, v0}, LGN1;-><init>(LHN1;I)V

    invoke-static {p1}, Lje0;->t(Lte0;)LrR;

    move-result-object p1

    iput-object p1, p0, LHN1;->i:LrR;

    return-void
.end method

.method public static f(LHN1;ILyF;)Ljava/lang/Object;
    .locals 3

    new-instance v0, LMY1;

    const/4 v1, 0x0

    const/4 v2, 0x7

    invoke-direct {v0, v1, v2}, LMY1;-><init>(Ljava/lang/Object;I)V

    iget-object v1, p0, LHN1;->a:LLl1;

    invoke-virtual {v1}, LLl1;->h()I

    move-result v1

    sub-int/2addr p1, v1

    int-to-float p1, p1

    check-cast p2, LAF;

    invoke-static {p0, p1, v0, p2}, LZI;->f(LdO1;FLf80;LAF;)Ljava/lang/Object;

    move-result-object p0

    sget-object p1, LTG;->a:LTG;

    if-ne p0, p1, :cond_0

    return-object p0

    :cond_0
    sget-object p0, LTi2;->a:LTi2;

    return-object p0
.end method


# virtual methods
.method public final a()Z
    .locals 1

    iget-object v0, p0, LHN1;->g:LFP;

    invoke-virtual {v0}, LFP;->a()Z

    move-result v0

    return v0
.end method

.method public final b(LZ31;Lkotlin/jvm/functions/Function2;LAF;)Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, LHN1;->g:LFP;

    invoke-virtual {v0, p1, p2, p3}, LFP;->b(LZ31;Lkotlin/jvm/functions/Function2;LAF;)Ljava/lang/Object;

    move-result-object p1

    sget-object p2, LTG;->a:LTG;

    if-ne p1, p2, :cond_0

    return-object p1

    :cond_0
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

.method public final c()Z
    .locals 1

    iget-object v0, p0, LHN1;->i:LrR;

    invoke-virtual {v0}, LrR;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    return v0
.end method

.method public final d()Z
    .locals 1

    iget-object v0, p0, LHN1;->h:LrR;

    invoke-virtual {v0}, LrR;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    return v0
.end method

.method public final e(F)F
    .locals 1

    iget-object v0, p0, LHN1;->g:LFP;

    invoke-virtual {v0, p1}, LFP;->e(F)F

    move-result p1

    return p1
.end method
