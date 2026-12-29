.class public final LbK0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lph0;


# static fields
.field public static final b:LbK0;

.field public static final c:LbK0;


# instance fields
.field public final synthetic a:I


# direct methods
.method static synthetic constructor <clinit>()V
    .locals 2

    new-instance v0, LbK0;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, LbK0;-><init>(I)V

    sput-object v0, LbK0;->b:LbK0;

    new-instance v0, LbK0;

    const/4 v1, 0x1

    invoke-direct {v0, v1}, LbK0;-><init>(I)V

    sput-object v0, LbK0;->c:LbK0;

    return-void
.end method

.method public synthetic constructor <init>(I)V
    .locals 0

    iput p1, p0, LbK0;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(Landroid/content/Context;Ljava/lang/String;)Ljava/io/File;
    .locals 1

    iget v0, p0, LbK0;->a:I

    packed-switch v0, :pswitch_data_0

    invoke-static {p1, p2}, LUv2;->a0(Landroid/content/Context;Ljava/lang/String;)Ljava/io/File;

    move-result-object p1

    return-object p1

    :pswitch_0
    invoke-static {p1, p2}, LpY0;->m(Landroid/content/Context;Ljava/lang/String;)Ljava/io/File;

    move-result-object p1

    return-object p1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final b(Landroid/content/Context;Ljava/lang/String;)Ljava/lang/Object;
    .locals 7

    iget v0, p0, LbK0;->a:I

    packed-switch v0, :pswitch_data_0

    new-instance v0, LaK0;

    const/4 v1, 0x1

    invoke-direct {v0, p1, p2, v1}, LaK0;-><init>(Landroid/content/Context;Ljava/lang/String;I)V

    sget-object p1, LJU;->a:LAP;

    sget-object p1, LIO;->b:LIO;

    invoke-static {}, LYI;->b()Lk32;

    move-result-object p2

    invoke-virtual {p1, p2}, Lr0;->plus(LHG;)LHG;

    move-result-object p1

    invoke-static {p1}, LZI;->b(LHG;)LuF;

    move-result-object p1

    new-instance p2, Lq70;

    sget-object v1, LTA1;->g:LTA1;

    new-instance v2, Lma;

    const/16 v3, 0x16

    invoke-direct {v2, v0, v3}, Lma;-><init>(Lte0;I)V

    invoke-direct {p2, v1, v2}, Lq70;-><init>(LKQ1;Lte0;)V

    new-instance v0, LWq1;

    new-instance v1, Lbz2;

    const/16 v2, 0x1d

    invoke-direct {v1, v2}, Lbz2;-><init>(I)V

    new-instance v2, LCJ;

    const/4 v3, 0x0

    sget-object v4, Ls00;->a:Ls00;

    invoke-direct {v2, v4, v3}, LCJ;-><init>(Ljava/util/List;LyF;)V

    invoke-static {v2}, LUv2;->R(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v2

    new-instance v3, LAK;

    invoke-direct {v3, p2, v2, v1, p1}, LAK;-><init>(Lq70;Ljava/util/List;LZG;LSG;)V

    invoke-direct {v0, v3}, LWq1;-><init>(LTJ;)V

    new-instance p1, LWq1;

    invoke-direct {p1, v0}, LWq1;-><init>(LTJ;)V

    return-object p1

    :pswitch_0
    sget-object v1, LUJ0;->a:LUJ0;

    new-instance v5, LaK0;

    const/4 v0, 0x0

    invoke-direct {v5, p1, p2, v0}, LaK0;-><init>(Landroid/content/Context;Ljava/lang/String;I)V

    const/16 v6, 0xe

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    invoke-static/range {v1 .. v6}, LW81;->k(LKQ1;LT41;Ljava/util/List;LSG;Lte0;I)LAK;

    move-result-object p1

    return-object p1

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
