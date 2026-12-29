.class public final synthetic LNX1;
.super Lbf0;
.source "SourceFile"

# interfaces
.implements Lte0;


# static fields
.field public static final b:LNX1;


# direct methods
.method static constructor <clinit>()V
    .locals 6

    new-instance v0, LNX1;

    const-string v4, "<init>()V"

    const/4 v5, 0x0

    const/4 v1, 0x0

    const-class v2, LGZ;

    const-string v3, "<init>"

    invoke-direct/range {v0 .. v5}, Lbf0;-><init>(ILjava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    sput-object v0, LNX1;->b:LNX1;

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 1

    new-instance v0, LGZ;

    invoke-direct {v0}, LGZ;-><init>()V

    return-object v0
.end method
