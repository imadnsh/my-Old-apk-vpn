.class public final synthetic Lm40;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:LN30;

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:Z

.field public final synthetic d:Lte0;

.field public final synthetic e:I


# direct methods
.method public synthetic constructor <init>(LN30;Ljava/lang/String;ZLte0;I)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lm40;->a:LN30;

    iput-object p2, p0, Lm40;->b:Ljava/lang/String;

    iput-boolean p3, p0, Lm40;->c:Z

    iput-object p4, p0, Lm40;->d:Lte0;

    iput p5, p0, Lm40;->e:I

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    move-object v4, p1

    check-cast v4, LXB;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    iget p1, p0, Lm40;->e:I

    or-int/lit8 p1, p1, 0x1

    invoke-static {p1}, LCg2;->r0(I)I

    move-result v5

    iget-object v0, p0, Lm40;->a:LN30;

    iget-object v1, p0, Lm40;->b:Ljava/lang/String;

    iget-boolean v2, p0, Lm40;->c:Z

    iget-object v3, p0, Lm40;->d:Lte0;

    invoke-static/range {v0 .. v5}, Lr40;->e(LN30;Ljava/lang/String;ZLte0;LXB;I)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
