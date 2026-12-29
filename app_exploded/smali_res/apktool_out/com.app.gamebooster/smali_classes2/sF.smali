.class public final synthetic LsF;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Ljava/lang/String;

.field public final synthetic b:Z

.field public final synthetic c:LnF;

.field public final synthetic d:Lh11;

.field public final synthetic e:LHe0;

.field public final synthetic f:Lte0;

.field public final synthetic g:I


# direct methods
.method public synthetic constructor <init>(Ljava/lang/String;ZLnF;Lh11;LHe0;Lte0;I)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LsF;->a:Ljava/lang/String;

    iput-boolean p2, p0, LsF;->b:Z

    iput-object p3, p0, LsF;->c:LnF;

    iput-object p4, p0, LsF;->d:Lh11;

    iput-object p5, p0, LsF;->e:LHe0;

    iput-object p6, p0, LsF;->f:Lte0;

    iput p7, p0, LsF;->g:I

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    move-object v6, p1

    check-cast v6, LXB;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget p1, p0, LsF;->g:I

    or-int/lit8 p1, p1, 0x1

    invoke-static {p1}, LCg2;->r0(I)I

    move-result v7

    iget-object v0, p0, LsF;->a:Ljava/lang/String;

    iget-boolean v1, p0, LsF;->b:Z

    iget-object v2, p0, LsF;->c:LnF;

    iget-object v3, p0, LsF;->d:Lh11;

    iget-object v4, p0, LsF;->e:LHe0;

    iget-object v5, p0, LsF;->f:Lte0;

    invoke-static/range {v0 .. v7}, LtF;->c(Ljava/lang/String;ZLnF;Lh11;LHe0;Lte0;LXB;I)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
