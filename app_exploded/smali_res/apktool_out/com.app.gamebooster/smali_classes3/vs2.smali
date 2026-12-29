.class public final Lvs2;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final c:Lza;


# instance fields
.field public final a:Lws2;

.field public final b:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lza;

    const/16 v1, 0x19

    invoke-direct {v0, v1}, Lza;-><init>(I)V

    sput-object v0, Lvs2;->c:Lza;

    return-void
.end method

.method public constructor <init>(Lws2;I)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lvs2;->a:Lws2;

    iput p2, p0, Lvs2;->b:I

    return-void
.end method
