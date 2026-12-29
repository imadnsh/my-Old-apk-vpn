.class public final Ldk;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:LIU;

.field public final b:Lkotlin/jvm/functions/Function1;

.field public final c:Lte0;

.field public final d:Lte0;

.field public final e:Lte0;

.field public final f:Lte0;

.field public final g:Lp8;


# direct methods
.method public constructor <init>(LIU;Lp8;)V
    .locals 8

    new-instance v0, LV;

    sget-object v2, LUS;->a:LUS;

    const/4 v6, 0x0

    const/16 v7, 0x11

    const/4 v1, 0x1

    const-class v3, LUS;

    const-string v4, "deviceId"

    const-string v5, "deviceId(Landroid/content/Context;)Ljava/lang/String;"

    invoke-direct/range {v0 .. v7}, LV;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;II)V

    new-instance v1, Ly2;

    const/4 v2, 0x7

    invoke-direct {v1, v2}, Ly2;-><init>(I)V

    new-instance v2, Ly2;

    const/16 v3, 0x8

    invoke-direct {v2, v3}, Ly2;-><init>(I)V

    new-instance v3, Ly2;

    const/16 v4, 0x9

    invoke-direct {v3, v4}, Ly2;-><init>(I)V

    new-instance v4, Ly2;

    const/16 v5, 0xa

    invoke-direct {v4, v5}, Ly2;-><init>(I)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Ldk;->a:LIU;

    iput-object v0, p0, Ldk;->b:Lkotlin/jvm/functions/Function1;

    iput-object v1, p0, Ldk;->c:Lte0;

    iput-object v2, p0, Ldk;->d:Lte0;

    iput-object v3, p0, Ldk;->e:Lte0;

    iput-object v4, p0, Ldk;->f:Lte0;

    iput-object p2, p0, Ldk;->g:Lp8;

    return-void
.end method
